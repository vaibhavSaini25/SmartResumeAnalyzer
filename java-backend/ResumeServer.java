import java.util.UUID;
import java.util.Map;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResumeServer {

    private static final Map<String, Integer> sessions =
            new ConcurrentHashMap<>();

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0
        );

        // ================= SIGNUP =================

        server.createContext("/api/signup", exchange -> {

            if (!handleRequestMethod(exchange)) return;

            char[] passwordChars = null;

            try {
                String data = readRequestBody(exchange);

                String name = extractString(data, "name");
                String email = extractString(data, "email");
                String password = extractString(data, "password");

                if (name == null || name.trim().isEmpty()
                        || email == null || email.trim().isEmpty()
                        || password == null || password.length() < 8) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Invalid registration details.\"}");
                    return;
                }

                passwordChars = password.toCharArray();

                UserDAO userDAO = new UserDAO();

                boolean registered = userDAO.registerUser(
                        name.trim(), email.trim(), passwordChars
                );

                if (registered) {
                    sendResponse(exchange, 201,
                            "{\"message\":\"Registration successful.\"}");
                } else {
                    sendResponse(exchange, 409,
                            "{\"error\":\"Registration could not be completed.\"}");
                }

            } catch (SQLException e) {

                e.printStackTrace();

                sendResponse(exchange, 409,
                        "{\"error\":\"Registration failed. Email may already exist.\"}");

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 400,
                        "{\"error\":\"Invalid registration request.\"}");

            } finally {

                if (passwordChars != null) {
                    Arrays.fill(passwordChars, '\0');
                }
            }
        });


        // ================= LOGIN =================

        server.createContext("/api/login", exchange -> {

            if (!handleRequestMethod(exchange)) return;

            char[] passwordChars = null;

            try {
                String data = readRequestBody(exchange);

                String email = extractString(data, "email");
                String password = extractString(data, "password");

                if (email == null || email.trim().isEmpty()
                        || password == null || password.isEmpty()) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Email and password are required.\"}");
                    return;
                }

                passwordChars = password.toCharArray();

                UserDAO userDAO = new UserDAO();

                boolean valid = userDAO.loginUser(
                        email.trim(), passwordChars
                );

                if (!valid) {

                    sendResponse(exchange, 401,
                            "{\"error\":\"Invalid email or password.\"}");
                    return;
                }

                int userId = userDAO.getUserIdByEmail(email.trim());

                if (userId == -1) {

                    sendResponse(exchange, 401,
                            "{\"error\":\"User not found.\"}");
                    return;
                }

                String role = getUserRole(userId);

                String token = UUID.randomUUID().toString();

                sessions.put(token, userId);

                String response = "{"
                        + "\"message\":\"Login successful\","
                        + "\"token\":\"" + jsonEscape(token) + "\","
                        + "\"userId\":" + userId + ","
                        + "\"role\":\"" + jsonEscape(role) + "\""
                        + "}";

                sendResponse(exchange, 200, response);

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Login failed due to a server error.\"}");

            } finally {

                if (passwordChars != null) {
                    Arrays.fill(passwordChars, '\0');
                }
            }
        });


        // ================= RESUME =================

        server.createContext("/api/resume", exchange -> {

            if (!handleRequestMethod(exchange)) return;

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            try {
                String data = readRequestBody(exchange);

                String name = extractString(data, "name");
                String email = extractString(data, "email");
                String education = extractString(data, "education");
                String experience = extractString(data, "experience");
                String skills = extractString(data, "skills");

                if (name == null || email == null || skills == null
                        || name.trim().isEmpty()
                        || email.trim().isEmpty()
                        || skills.trim().isEmpty()) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Please provide valid resume details.\"}");
                    return;
                }

                ResumeDAO resumeDAO = new ResumeDAO();

                int resumeId = resumeDAO.saveResume(
                        userId,
                        name.trim(),
                        email.trim(),
                        education == null ? "" : education.trim(),
                        experience == null ? "" : experience.trim(),
                        skills.trim()
                );

                if (resumeId == -1) {

                    sendResponse(exchange, 500,
                            "{\"error\":\"Resume could not be saved.\"}");
                    return;
                }

                sendResponse(exchange, 201,
                        "{\"message\":\"Resume saved successfully.\","
                        + "\"resumeId\":" + resumeId + "}");

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Resume saving failed.\"}");
            }
        });


        // ================= NORMAL JOB MATCHING =================

        server.createContext("/api/match", exchange -> {

            if (!handleRequestMethod(exchange)) return;

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            try {
                String data = readRequestBody(exchange);

                String jobTitle = extractString(data, "jobTitle");
                String companyName = extractString(data, "companyName");

                List<String> requiredSkills =
                        extractSkills(data, "requiredSkills");

                ResumeDAO resumeDAO = new ResumeDAO();

                int resumeId = resumeDAO.getLatestResumeId(userId);

                String resumeSkillsText =
                        resumeDAO.getLatestResumeSkills(userId);

                if (resumeId == -1 || resumeSkillsText == null) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Please save your resume before matching.\"}");
                    return;
                }

                if (jobTitle == null || jobTitle.trim().isEmpty()
                        || companyName == null
                        || companyName.trim().isEmpty()
                        || requiredSkills.isEmpty()) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Please provide job details and required skills.\"}");
                    return;
                }

                List<String> resumeSkills =
                        splitSkills(resumeSkillsText);

                JobDAO jobDAO = new JobDAO();

                int jobId = jobDAO.saveJob(
                        jobTitle.trim(),
                        companyName.trim(),
                        String.join(", ", requiredSkills)
                );

                if (jobId == -1) {

                    sendResponse(exchange, 500,
                            "{\"error\":\"Job details could not be saved.\"}");
                    return;
                }

                SkillMatcher matcher = new SkillMatcher();

                SkillMatcher.MatchResult result =
                        matcher.compareSkillLists(
                                resumeSkills, requiredSkills
                        );

                int resultId = saveMatch(
                        resumeId, jobId, result
                );

                if (resultId == -1) {

                    sendResponse(exchange, 500,
                            "{\"error\":\"Match result could not be saved.\"}");
                    return;
                }

                sendMatchResponse(exchange, jobId, resultId, result);

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Job matching or database saving failed.\"}");
            }
        });


        // ================= MATCH SAVED JOB =================

        server.createContext("/api/match-saved-job", exchange -> {

            if (!handleRequestMethod(exchange)) return;

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            try {
                String data = readRequestBody(exchange);

                String jobIdText = extractString(data, "jobId");

                if (jobIdText == null) {
                    jobIdText = extractNumber(data, "jobId");
                }

                if (jobIdText == null) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Job ID is required.\"}");
                    return;
                }

                int jobId = Integer.parseInt(jobIdText);

                ResumeDAO resumeDAO = new ResumeDAO();

                int resumeId = resumeDAO.getLatestResumeId(userId);

                String resumeSkillsText =
                        resumeDAO.getLatestResumeSkills(userId);

                if (resumeId == -1 || resumeSkillsText == null) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"Please save your resume before matching.\"}");
                    return;
                }

                String requiredSkillsText;

                try (Connection connection = DBConnection.getConnection();
                     PreparedStatement statement =
                             connection.prepareStatement(
                                     "SELECT required_skills FROM jobs WHERE job_id = ?")) {

                    statement.setInt(1, jobId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {

                            sendResponse(exchange, 404,
                                    "{\"error\":\"Selected job was not found.\"}");
                            return;
                        }

                        requiredSkillsText =
                                result.getString("required_skills");
                    }
                }

                List<String> resumeSkills =
                        splitSkills(resumeSkillsText);

                List<String> requiredSkills =
                        splitSkills(requiredSkillsText);

                if (requiredSkills.isEmpty()) {

                    sendResponse(exchange, 400,
                            "{\"error\":\"This job has no required skills.\"}");
                    return;
                }

                SkillMatcher matcher = new SkillMatcher();

                SkillMatcher.MatchResult result =
                        matcher.compareSkillLists(
                                resumeSkills, requiredSkills
                        );

                int resultId = saveMatch(
                        resumeId, jobId, result
                );

                if (resultId == -1) {

                    sendResponse(exchange, 500,
                            "{\"error\":\"Match result could not be saved.\"}");
                    return;
                }

                sendMatchResponse(exchange, jobId, resultId, result);

            } catch (NumberFormatException e) {

                sendResponse(exchange, 400,
                        "{\"error\":\"Invalid job ID.\"}");

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Saved job matching failed.\"}");
            }
        });


        // ================= SAVED JOBS =================

        server.createContext("/api/jobs", exchange -> {

            if (!handleJobsMethod(exchange)) return;

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            try {

                JobDAO jobDAO = new JobDAO();

                if (exchange.getRequestMethod().equals("GET")) {

                    List<String[]> jobs = jobDAO.getAllJobs();

                    sendResponse(exchange, 200, toJsonJobs(jobs));
                    return;
                }

                if (exchange.getRequestMethod().equals("POST")) {

                    // Only administrators can add jobs.

                    if (!isAdmin(userId)) {

                        sendResponse(exchange, 403,
                                "{\"error\":\"Administrator access required.\"}");
                        return;
                    }

                    String data = readRequestBody(exchange);

                    String jobTitle = extractString(data, "jobTitle");
                    String companyName = extractString(data, "companyName");

                    String requiredSkills =
                            extractString(data, "requiredSkills");

                    if (jobTitle == null || jobTitle.trim().isEmpty()
                            || companyName == null
                            || companyName.trim().isEmpty()
                            || requiredSkills == null
                            || requiredSkills.trim().isEmpty()) {

                        sendResponse(exchange, 400,
                                "{\"error\":\"Please provide all job details.\"}");
                        return;
                    }

                    int jobId = jobDAO.saveJob(
                            jobTitle.trim(),
                            companyName.trim(),
                            requiredSkills.trim()
                    );

                    if (jobId == -1) {

                        sendResponse(exchange, 500,
                                "{\"error\":\"Job could not be saved.\"}");
                        return;
                    }

                    sendResponse(exchange, 201,
                            "{\"message\":\"Job saved successfully.\","
                            + "\"jobId\":" + jobId + "}");
                }

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Saved jobs request failed.\"}");
            }
        });

        // ================= GET RESUME DETAILS =================

server.createContext("/api/resume-details", exchange -> {

    setCorsHeaders(exchange, "GET, OPTIONS");

    String method = exchange.getRequestMethod();

    if (method.equals("OPTIONS")) {
        exchange.sendResponseHeaders(204, -1);
        exchange.close();
        return;
    }

    if (!method.equals("GET")) {
        sendResponse(exchange, 405,
                "{\"error\":\"Method not allowed.\"}");
        return;
    }

    Integer userId = getAuthenticatedUserId(exchange);

    if (userId == null) {
        sendResponse(exchange, 401,
                "{\"error\":\"Please log in first.\"}");
        return;
    }

    String sql = "SELECT resume_id, name, email, education, "
            + "experience, skills "
            + "FROM resumes WHERE user_id = ? "
            + "ORDER BY resume_id DESC LIMIT 1";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setInt(1, userId);

        try (ResultSet result = statement.executeQuery()) {

            if (!result.next()) {
                sendResponse(exchange, 404,
                        "{\"error\":\"Please save your resume first.\"}");
                return;
            }

            String response = "{"
                    + "\"resumeId\":" + result.getInt("resume_id") + ","
                    + "\"name\":\""
                    + jsonEscape(result.getString("name")) + "\","
                    + "\"email\":\""
                    + jsonEscape(result.getString("email")) + "\","
                    + "\"education\":\""
                    + jsonEscape(result.getString("education")) + "\","
                    + "\"experience\":\""
                    + jsonEscape(result.getString("experience")) + "\","
                    + "\"skills\":\""
                    + jsonEscape(result.getString("skills")) + "\""
                    + "}";

            sendResponse(exchange, 200, response);
        }

    } catch (Exception e) {

        e.printStackTrace();

        sendResponse(exchange, 500,
                "{\"error\":\"Unable to retrieve resume details.\"}");
    }
});


        // ================= RESUME STRENGTH SCORE =================

        server.createContext("/api/resume-strength", exchange -> {

            setCorsHeaders(exchange, "GET, OPTIONS");

            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            if (!method.equals("GET")) {

                sendResponse(exchange, 405,
                        "{\"error\":\"Method not allowed.\"}");
                return;
            }

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "SELECT name, email, education, experience, skills "
                         + "FROM resumes WHERE user_id = ? "
                         + "ORDER BY resume_id DESC LIMIT 1")) {

                statement.setInt(1, userId);

                try (ResultSet result = statement.executeQuery()) {

                    if (!result.next()) {

                        sendResponse(exchange, 404,
                                "{\"error\":\"Please save your resume first.\"}");
                        return;
                    }

                    String name = result.getString("name");
                    String email = result.getString("email");
                    String education = result.getString("education");
                    String experience = result.getString("experience");
                    String skills = result.getString("skills");

                    int score = 0;

                    List<String> strengths = new ArrayList<>();
                    List<String> improvements = new ArrayList<>();

                    if (name != null && !name.trim().isEmpty()) {
                        score += 10;
                        strengths.add("Name is provided");
                    } else {
                        improvements.add("Add your full name");
                    }

                    if (email != null && !email.trim().isEmpty()) {
                        score += 10;
                        strengths.add("Email address is provided");
                    } else {
                        improvements.add("Add your email address");
                    }

                    if (education != null && !education.trim().isEmpty()) {
                        score += 20;
                        strengths.add("Education details are included");
                    } else {
                        improvements.add("Add your education details");
                    }

                    if (experience != null && !experience.trim().isEmpty()) {
                        score += 20;
                        strengths.add("Experience details are included");
                    } else {
                        improvements.add(
                                "Add your experience or relevant projects"
                        );
                    }

                    List<String> skillList = splitSkills(skills);

                    if (skillList.size() >= 8) {

                        score += 40;
                        strengths.add("Excellent number of skills listed");

                    } else if (skillList.size() >= 5) {

                        score += 30;
                        strengths.add("Good number of skills listed");
                        improvements.add("Add more relevant skills");

                    } else if (skillList.size() >= 3) {

                        score += 20;
                        strengths.add("Some relevant skills are listed");
                        improvements.add("Include at least 5 relevant skills");

                    } else if (skillList.size() > 0) {

                        score += 10;
                        improvements.add("Add more relevant skills");

                    } else {

                        improvements.add(
                                "Add your technical and professional skills"
                        );
                    }

                    String grade;

                    if (score >= 85) {
                        grade = "Excellent";
                    } else if (score >= 70) {
                        grade = "Very Good";
                    } else if (score >= 50) {
                        grade = "Good";
                    } else if (score >= 30) {
                        grade = "Needs Improvement";
                    } else {
                        grade = "Beginner";
                    }

                    String response = "{"
                            + "\"score\":" + score + ","
                            + "\"grade\":\"" + jsonEscape(grade) + "\","
                            + "\"strengths\":"
                            + toJsonStringArray(strengths) + ","
                            + "\"improvements\":"
                            + toJsonStringArray(improvements)
                            + "}";

                    sendResponse(exchange, 200, response);
                }

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Resume strength analysis failed.\"}");
            }
        });


        // ================= APPLICATION TRACKING =================

        server.createContext("/api/applications", exchange -> {

            setCorsHeaders(exchange, "GET, POST, PUT, OPTIONS");

            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            if (!method.equals("GET")
                    && !method.equals("POST")
                    && !method.equals("PUT")) {

                sendResponse(exchange, 405,
                        "{\"error\":\"Method not allowed.\"}");
                return;
            }

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            try (Connection connection = DBConnection.getConnection()) {

                // GET APPLICATIONS

                if (method.equals("GET")) {

                    String sql =
                            "SELECT a.application_id, a.job_id, "
                            + "a.application_status, a.applied_date, a.notes, "
                            + "j.job_title, j.company_name "
                            + "FROM applications a "
                            + "JOIN jobs j ON a.job_id = j.job_id "
                            + "WHERE a.user_id = ? "
                            + "ORDER BY a.applied_date DESC";

                    List<String> applications = new ArrayList<>();

                    try (PreparedStatement statement =
                                 connection.prepareStatement(sql)) {

                        statement.setInt(1, userId);

                        try (ResultSet result = statement.executeQuery()) {

                            while (result.next()) {

                                String application = "{"
                                        + "\"applicationId\":"
                                        + result.getInt("application_id") + ","
                                        + "\"jobId\":"
                                        + result.getInt("job_id") + ","
                                        + "\"jobTitle\":\""
                                        + jsonEscape(result.getString("job_title")) + "\","
                                        + "\"companyName\":\""
                                        + jsonEscape(result.getString("company_name")) + "\","
                                        + "\"status\":\""
                                        + jsonEscape(result.getString("application_status")) + "\","
                                        + "\"appliedDate\":\""
                                        + jsonEscape(String.valueOf(
                                                result.getTimestamp("applied_date")
                                        )) + "\","
                                        + "\"notes\":\""
                                        + jsonEscape(result.getString("notes")) + "\""
                                        + "}";

                                applications.add(application);
                            }
                        }
                    }

                    sendResponse(exchange, 200,
                            "[" + String.join(",", applications) + "]");
                    return;
                }

                String data = readRequestBody(exchange);

                // POST APPLICATION

                if (method.equals("POST")) {

                    String jobIdText = extractNumber(data, "jobId");

                    if (jobIdText == null) {
                        jobIdText = extractString(data, "jobId");
                    }

                    if (jobIdText == null) {

                        sendResponse(exchange, 400,
                                "{\"error\":\"Job ID is required.\"}");
                        return;
                    }

                    int jobId = Integer.parseInt(jobIdText);

                    String notes = extractString(data, "notes");

                    String sql =
                            "INSERT INTO applications "
                            + "(user_id, job_id, application_status, notes) "
                            + "SELECT ?, job_id, 'Saved', ? FROM jobs "
                            + "WHERE job_id = ?";

                    try (PreparedStatement statement =
                                 connection.prepareStatement(
                                         sql,
                                         java.sql.Statement.RETURN_GENERATED_KEYS
                                 )) {

                        statement.setInt(1, userId);
                        statement.setString(2, notes == null ? "" : notes);
                        statement.setInt(3, jobId);

                        int rows = statement.executeUpdate();

                        if (rows == 0) {

                            sendResponse(exchange, 404,
                                    "{\"error\":\"Job was not found.\"}");
                            return;
                        }

                        try (ResultSet keys = statement.getGeneratedKeys()) {

                            if (keys.next()) {

                                sendResponse(exchange, 201,
                                        "{\"message\":\"Application added successfully.\","
                                        + "\"applicationId\":" + keys.getInt(1) + "}");
                                return;
                            }
                        }
                    }

                    sendResponse(exchange, 500,
                            "{\"error\":\"Application could not be saved.\"}");
                    return;
                }

                // PUT UPDATE APPLICATION STATUS

                if (method.equals("PUT")) {

                    String applicationIdText =
                            extractNumber(data, "applicationId");

                    String status = extractString(data, "status");

                    if (applicationIdText == null || status == null) {

                        sendResponse(exchange, 400,
                                "{\"error\":\"Application ID and status are required.\"}");
                        return;
                    }

                    int applicationId =
                            Integer.parseInt(applicationIdText);

                    List<String> allowedStatuses = Arrays.asList(
                            "Saved",
                            "Applied",
                            "Interview",
                            "Selected",
                            "Rejected"
                    );

                    if (!allowedStatuses.contains(status)) {

                        sendResponse(exchange, 400,
                                "{\"error\":\"Invalid application status.\"}");
                        return;
                    }

                    String sql =
                            "UPDATE applications "
                            + "SET application_status = ? "
                            + "WHERE application_id = ? AND user_id = ?";

                    try (PreparedStatement statement =
                                 connection.prepareStatement(sql)) {

                        statement.setString(1, status);
                        statement.setInt(2, applicationId);
                        statement.setInt(3, userId);

                        int rows = statement.executeUpdate();

                        if (rows == 0) {

                            sendResponse(exchange, 404,
                                    "{\"error\":\"Application not found.\"}");
                            return;
                        }

                        sendResponse(exchange, 200,
                                "{\"message\":\"Application status updated successfully.\"}");
                    }
                }

            } catch (NumberFormatException e) {

                sendResponse(exchange, 400,
                        "{\"error\":\"Invalid ID.\"}");

            } catch (SQLException e) {

                e.printStackTrace();

                if (e.getErrorCode() == 1062) {

                    sendResponse(exchange, 409,
                            "{\"error\":\"This job is already in your applications.\"}");

                } else {

                    sendResponse(exchange, 500,
                            "{\"error\":\"Application database operation failed.\"}");
                }

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Application tracking failed.\"}");
            }
        });


        // ================= MATCH HISTORY =================

        server.createContext("/api/match-history", exchange -> {

            setCorsHeaders(exchange, "GET, OPTIONS");

            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            if (!method.equals("GET")) {

                sendResponse(exchange, 405,
                        "{\"error\":\"Method not allowed.\"}");
                return;
            }

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            String sql =
                    "SELECT mr.resume_id, mr.job_id, "
                    + "mr.matched_skills, mr.missing_skills, "
                    + "mr.percentage, j.job_title, j.company_name "
                    + "FROM match_results mr "
                    + "JOIN resumes r ON mr.resume_id = r.resume_id "
                    + "JOIN jobs j ON mr.job_id = j.job_id "
                    + "WHERE r.user_id = ?";

            List<String> history = new ArrayList<>();

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, userId);

                try (ResultSet result = statement.executeQuery()) {

                    while (result.next()) {

                        String item = "{"
                                + "\"resumeId\":"
                                + result.getInt("resume_id") + ","
                                + "\"jobId\":"
                                + result.getInt("job_id") + ","
                                + "\"jobTitle\":\""
                                + jsonEscape(result.getString("job_title")) + "\","
                                + "\"companyName\":\""
                                + jsonEscape(result.getString("company_name")) + "\","
                                + "\"matchedSkills\":\""
                                + jsonEscape(result.getString("matched_skills")) + "\","
                                + "\"missingSkills\":\""
                                + jsonEscape(result.getString("missing_skills")) + "\","
                                + "\"percentage\":"
                                + result.getDouble("percentage")
                                + "}";

                        history.add(item);
                    }
                }

                sendResponse(exchange, 200,
                        "[" + String.join(",", history) + "]");

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Could not load match history.\"}");
            }
        });


        // ================= ADMIN STATISTICS =================

        server.createContext("/api/admin/stats", exchange -> {

            setCorsHeaders(exchange, "GET, OPTIONS");

            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            if (!method.equals("GET")) {

                sendResponse(exchange, 405,
                        "{\"error\":\"Method not allowed.\"}");
                return;
            }

            Integer userId = getAuthenticatedUserId(exchange);

            if (userId == null) {

                sendResponse(exchange, 401,
                        "{\"error\":\"Please log in first.\"}");
                return;
            }

            // Verify administrator role on the server.

            if (!isAdmin(userId)) {

                sendResponse(exchange, 403,
                        "{\"error\":\"Administrator access required.\"}");
                return;
            }

            String sql =
                    "SELECT "
                    + "(SELECT COUNT(*) FROM users) AS total_users, "
                    + "(SELECT COUNT(*) FROM jobs) AS total_jobs, "
                    + "(SELECT COUNT(*) FROM resumes) AS total_resumes, "
                    + "(SELECT COUNT(*) FROM applications) AS total_applications";

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    String response = "{"
                            + "\"totalUsers\":"
                            + result.getInt("total_users") + ","
                            + "\"totalJobs\":"
                            + result.getInt("total_jobs") + ","
                            + "\"totalResumes\":"
                            + result.getInt("total_resumes") + ","
                            + "\"totalApplications\":"
                            + result.getInt("total_applications")
                            + "}";

                    sendResponse(exchange, 200, response);

                } else {

                    sendResponse(exchange, 500,
                            "{\"error\":\"Statistics could not be loaded.\"}");
                }

            } catch (Exception e) {

                e.printStackTrace();

                sendResponse(exchange, 500,
                        "{\"error\":\"Could not load admin statistics.\"}");
            }
        });


        // ================= START SERVER =================

        server.start();

        System.out.println("======================================");
        System.out.println("SMART RESUME ANALYZER AND JOB MATCHER");
        System.out.println("======================================");
        System.out.println("Server running at http://localhost:8080");
    }


    // ================= SAVE MATCH RESULT =================

    private static int saveMatch(
            int resumeId,
            int jobId,
            SkillMatcher.MatchResult result) throws SQLException {

        MatchResultDAO dao = new MatchResultDAO();

        return dao.saveMatchResult(
                resumeId,
                jobId,
                String.join(", ", result.getMatchedSkills()),
                String.join(", ", result.getMissingSkills()),
                result.getPercentage()
        );
    }


    // ================= SEND MATCH RESPONSE =================

    private static void sendMatchResponse(
            HttpExchange exchange,
            int jobId,
            int resultId,
            SkillMatcher.MatchResult result) throws IOException {

        String response = "{"
                + "\"jobId\":" + jobId + ","
                + "\"resultId\":" + resultId + ","
                + "\"matchedSkills\":"
                + toJsonArray(result.getMatchedSkills()) + ","
                + "\"missingSkills\":"
                + toJsonArray(result.getMissingSkills()) + ","
                + "\"percentage\":"
                + result.getPercentage()
                + "}";

        sendResponse(exchange, 200, response);
    }


    // ================= AUTHENTICATION =================

    private static Integer getAuthenticatedUserId(
            HttpExchange exchange) {

        String token = exchange.getRequestHeaders().getFirst(
                "X-Session-Token"
        );

        if (token == null || token.trim().isEmpty()) {
            return null;
        }

        return sessions.get(token);
    }


    // ================= GET USER ROLE =================

    private static String getUserRole(int userId) {

        String sql = "SELECT role FROM users WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    String role = result.getString("role");

                    if (role != null) {
                        return role;
                    }
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return "USER";
    }


    // ================= CHECK ADMIN =================

    private static boolean isAdmin(int userId) {

        return "ADMIN".equalsIgnoreCase(getUserRole(userId));
    }


    // ================= REQUEST METHODS =================

    private static boolean handleRequestMethod(
            HttpExchange exchange) throws IOException {

        setCorsHeaders(exchange, "POST, OPTIONS");

        String method = exchange.getRequestMethod();

        if (method.equals("OPTIONS")) {
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return false;
        }

        if (!method.equals("POST")) {

            sendResponse(exchange, 405,
                    "{\"error\":\"Method not allowed.\"}");
            return false;
        }

        return true;
    }


    private static boolean handleJobsMethod(
            HttpExchange exchange) throws IOException {

        setCorsHeaders(exchange, "GET, POST, OPTIONS");

        String method = exchange.getRequestMethod();

        if (method.equals("OPTIONS")) {
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return false;
        }

        if (!method.equals("GET") && !method.equals("POST")) {

            sendResponse(exchange, 405,
                    "{\"error\":\"Method not allowed.\"}");
            return false;
        }

        return true;
    }


    // ================= CORS HEADERS =================

    private static void setCorsHeaders(
            HttpExchange exchange, String methods) {

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Origin", "*"
        );

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Methods", methods
        );

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Headers",
                "Content-Type, X-Session-Token"
        );
    }


    // ================= READ REQUEST BODY =================

    private static String readRequestBody(
            HttpExchange exchange) throws IOException {

        return new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );
    }


    // ================= EXTRACT JSON STRING =================

    private static String extractString(
            String json, String key) {

        Pattern pattern = Pattern.compile(
                "\"" + Pattern.quote(key)
                + "\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\""
        );

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return unescapeJson(matcher.group(1));
        }

        return null;
    }


    // ================= EXTRACT JSON NUMBER =================

    private static String extractNumber(
            String json, String key) {

        Pattern pattern = Pattern.compile(
                "\"" + Pattern.quote(key)
                + "\"\\s*:\\s*(\\d+)"
        );

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }


    // ================= EXTRACT SKILL ARRAY =================

    private static List<String> extractSkills(
            String json, String key) {

        List<String> skills = new ArrayList<>();

        Pattern arrayPattern = Pattern.compile(
                "\"" + Pattern.quote(key)
                + "\"\\s*:\\s*\\[(.*?)]",
                Pattern.DOTALL
        );

        Matcher arrayMatcher = arrayPattern.matcher(json);

        if (!arrayMatcher.find()) return skills;

        String arrayContent = arrayMatcher.group(1);

        Pattern stringPattern = Pattern.compile(
                "\"((?:\\\\.|[^\"\\\\])*)\""
        );

        Matcher stringMatcher = stringPattern.matcher(arrayContent);

        while (stringMatcher.find()) {
            skills.add(unescapeJson(stringMatcher.group(1)));
        }

        return skills;
    }


    // ================= SPLIT SKILLS =================

    private static List<String> splitSkills(String skillsText) {

        List<String> skills = new ArrayList<>();

        if (skillsText == null || skillsText.trim().isEmpty()) {
            return skills;
        }

        for (String skill : skillsText.split(",")) {

            if (!skill.trim().isEmpty()) {
                skills.add(skill.trim());
            }
        }

        return skills;
    }


    // ================= JSON UNESCAPING =================

    private static String unescapeJson(String value) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < value.length(); i++) {

            char current = value.charAt(i);

            if (current == '\\' && i + 1 < value.length()) {

                char next = value.charAt(++i);

                switch (next) {

                    case '"':
                        result.append('"');
                        break;

                    case '\\':
                        result.append('\\');
                        break;

                    case '/':
                        result.append('/');
                        break;

                    case 'n':
                        result.append('\n');
                        break;

                    case 'r':
                        result.append('\r');
                        break;

                    case 't':
                        result.append('\t');
                        break;

                    case 'b':
                        result.append('\b');
                        break;

                    case 'f':
                        result.append('\f');
                        break;

                    case 'u':

                        if (i + 4 < value.length()) {

                            String hex = value.substring(i + 1, i + 5);

                            try {

                                result.append(
                                        (char) Integer.parseInt(hex, 16)
                                );

                                i += 4;

                            } catch (NumberFormatException e) {

                                result.append("\\u").append(hex);
                                i += 4;
                            }
                        }

                        break;

                    default:
                        result.append(next);
                        break;
                }

            } else {

                result.append(current);
            }
        }

        return result.toString();
    }


    // ================= SKILLS JSON ARRAY =================

    private static String toJsonArray(Set<String> skills) {

        StringBuilder json = new StringBuilder("[");

        boolean first = true;

        for (String skill : skills) {

            if (!first) {
                json.append(",");
            }

            json.append("\"")
                    .append(jsonEscape(skill))
                    .append("\"");

            first = false;
        }

        json.append("]");

        return json.toString();
    }


    // ================= STRING JSON ARRAY =================

    private static String toJsonStringArray(List<String> values) {

        StringBuilder json = new StringBuilder("[");

        for (int i = 0; i < values.size(); i++) {

            if (i > 0) {
                json.append(",");
            }

            json.append("\"")
                    .append(jsonEscape(values.get(i)))
                    .append("\"");
        }

        json.append("]");

        return json.toString();
    }


    // ================= JOBS JSON ARRAY =================

    private static String toJsonJobs(List<String[]> jobs) {

        StringBuilder json = new StringBuilder("[");

        for (int i = 0; i < jobs.size(); i++) {

            String[] job = jobs.get(i);

            if (i > 0) {
                json.append(",");
            }

            json.append("{")
                    .append("\"jobId\":").append(job[0]).append(",")
                    .append("\"jobTitle\":\"")
                    .append(jsonEscape(job[1])).append("\",")
                    .append("\"companyName\":\"")
                    .append(jsonEscape(job[2])).append("\",")
                    .append("\"requiredSkills\":\"")
                    .append(jsonEscape(job[3])).append("\"")
                    .append("}");
        }

        json.append("]");

        return json.toString();
    }


    // ================= JSON ESCAPING =================

    private static String jsonEscape(String value) {

        if (value == null) return "";

        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }


    // ================= SEND RESPONSE =================

    private static void sendResponse(
            HttpExchange exchange,
            int statusCode,
            String response) throws IOException {

        exchange.getResponseHeaders().set(
                "Content-Type",
                "application/json; charset=UTF-8"
        );

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Origin", "*"
        );

        byte[] responseBytes =
                response.getBytes(StandardCharsets.UTF_8);

        exchange.sendResponseHeaders(
                statusCode, responseBytes.length
        );

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(responseBytes);
        }
    }
}