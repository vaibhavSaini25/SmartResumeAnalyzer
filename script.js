"use strict";

const API_BASE = "http://localhost:8080";

function getStoredObject(key) {
    try {
        return JSON.parse(sessionStorage.getItem(key) || "null");
    } catch {
        return null;
    }
}

function setMessage(id, message, isError = true) {
    const element = document.getElementById(id);

    if (element) {
        element.textContent = message;
        element.style.color = isError ? "#d44b5a" : "#16865b";
    }
}

function splitSkills(value) {
    return value
        .split(",")
        .map(skill => skill.trim())
        .filter(skill => skill.length > 0);
}

function getAuthHeaders() {
    return {
        "Content-Type": "application/json",
        "X-Session-Token": sessionStorage.getItem("sessionToken") || ""
    };
}


// SIGN UP
const signupForm = document.getElementById("signupForm");

if (signupForm) {
    signupForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const name = document.getElementById("signupName").value.trim();
        const email = document.getElementById("signupEmail").value.trim();
        const password = document.getElementById("signupPassword").value;
        const confirmPassword = document.getElementById("confirmPassword").value;

        if (!name || !email || !password) {
            setMessage("signupMessage", "Please fill in all fields.");
            return;
        }

        if (password.length < 8) {
            setMessage("signupMessage", "Password must contain at least 8 characters.");
            return;
        }

        if (password !== confirmPassword) {
            setMessage("signupMessage", "Passwords do not match.");
            return;
        }

        const button = signupForm.querySelector("button");

        if (button) {
            button.disabled = true;
            button.textContent = "Registering...";
        }

        try {
            const response = await fetch(`${API_BASE}/api/signup`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ name, email, password })
            });

            const result = await response.json();

            if (!response.ok) {
                throw new Error(result.error || "Registration failed.");
            }

            setMessage(
                "signupMessage",
                "Registration successful! Please log in.",
                false
            );

            setTimeout(() => {
                window.location.href = "login.html";
            }, 1000);

        } catch (error) {
            setMessage(
                "signupMessage",
                error.message || "Cannot connect to Java server."
            );

            if (button) {
                button.disabled = false;
                button.textContent = "Sign Up";
            }
        }
    });
}


// LOGIN WITH ROLE-BASED REDIRECTION
const loginForm = document.getElementById("loginForm");

if (loginForm) {
    loginForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const email = document.getElementById("loginEmail").value.trim();
        const password = document.getElementById("loginPassword").value;

        if (!email || !password) {
            setMessage("loginMessage", "Please enter your email and password.");
            return;
        }

        const button = loginForm.querySelector("button");

        if (button) {
            button.disabled = true;
            button.textContent = "Logging in...";
        }

        try {
            const response = await fetch(`${API_BASE}/api/login`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ email, password })
            });

            const result = await response.json();

            if (!response.ok) {
                throw new Error(result.error || "Login failed.");
            }

            if (!result.token || !result.userId) {
                throw new Error("Invalid login response from server.");
            }

            const role = String(result.role || "USER").toUpperCase();

            sessionStorage.setItem("sessionToken", result.token);

            sessionStorage.setItem(
                "currentUser",
                JSON.stringify({
                    email: email,
                    name: email.split("@")[0],
                    userId: result.userId,
                    role: role
                })
            );

            if (role === "ADMIN") {
                window.location.href = "admin-dashboard.html";
            } else {
                window.location.href = "dashboard.html";
            }

        } catch (error) {
            setMessage(
                "loginMessage",
                error.message || "Cannot connect to Java server."
            );

            if (button) {
                button.disabled = false;
                button.textContent = "Login";
            }
        }
    });
}


// RESUME FORM
const resumeForm = document.getElementById("resumeForm");

if (resumeForm) {
    const user = getStoredObject("currentUser");

    if (user) {
        document.getElementById("fullName").value = user.name || "";
        document.getElementById("resumeEmail").value = user.email || "";
    }

    resumeForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const resume = {
            name: document.getElementById("fullName").value.trim(),
            email: document.getElementById("resumeEmail").value.trim(),
            education: document.getElementById("education").value.trim(),
            experience: document.getElementById("experience").value.trim(),
            skills: document.getElementById("resumeSkills").value.trim()
        };

        if (!resume.name || !resume.email || !resume.skills) {
            setMessage(
                "resumeMessage",
                "Please fill in your name, email and skills."
            );
            return;
        }

        sessionStorage.setItem("resumeData", JSON.stringify(resume));

        const button = resumeForm.querySelector("button");

        if (button) {
            button.disabled = true;
            button.textContent = "Submitting...";
        }

        try {
            const response = await fetch(`${API_BASE}/api/resume`, {
                method: "POST",
                headers: getAuthHeaders(),
                body: JSON.stringify(resume)
            });

            const result = await response.json();

            if (!response.ok) {
                throw new Error(result.error || "Resume submission failed.");
            }

            window.location.href = "saved-jobs.html";

        } catch (error) {
            setMessage(
                "resumeMessage",
                error.message || "Resume submission failed."
            );

            if (button) {
                button.disabled = false;
                button.textContent = "Save Resume Details & Continue";
            }
        }
    });
}


// JOB REQUIREMENTS FORM
const jobForm = document.getElementById("jobForm");

if (jobForm) {
    jobForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const resume = getStoredObject("resumeData");

        if (!resume || !resume.skills) {
            setMessage("jobMessage", "Please enter your resume details first.");
            return;
        }

        const job = {
            title: document.getElementById("jobTitle").value.trim(),
            company: document.getElementById("companyName").value.trim(),
            skills: document.getElementById("requiredSkills").value.trim()
        };

        if (!job.title || !job.skills) {
            setMessage("jobMessage", "Please enter a job title and required skills.");
            return;
        }

        const resumeSkills = splitSkills(resume.skills);
        const requiredSkills = splitSkills(job.skills);

        if (!resumeSkills.length || !requiredSkills.length) {
            setMessage(
                "jobMessage",
                "Please enter valid skills separated by commas."
            );
            return;
        }

        sessionStorage.setItem("jobData", JSON.stringify(job));

        const button = jobForm.querySelector("button");

        if (button) {
            button.disabled = true;
            button.textContent = "Analyzing...";
        }

        try {
            const response = await fetch(`${API_BASE}/api/match`, {
                method: "POST",
                headers: getAuthHeaders(),
                body: JSON.stringify({
                    jobTitle: job.title,
                    companyName: job.company,
                    resumeSkills,
                    requiredSkills
                })
            });

            const result = await response.json();

            if (!response.ok) {
                throw new Error(result.error || "Job matching failed.");
            }

            validateMatchResult(result);

            sessionStorage.setItem("matchResult", JSON.stringify(result));
            window.location.href = "conclusion.html";

        } catch (error) {
            setMessage("jobMessage", error.message);

            if (button) {
                button.disabled = false;
                button.textContent = "Analyze Resume";
            }
        }
    });
}


// VALIDATE MATCH RESULT
function validateMatchResult(result) {
    if (
        !Array.isArray(result.matchedSkills) ||
        !Array.isArray(result.missingSkills) ||
        typeof result.percentage !== "number" ||
        !Number.isFinite(result.percentage)
    ) {
        throw new Error("Unexpected matching result from server.");
    }
}


// CONCLUSION PAGE
if (document.getElementById("matchPercentage")) {
    const resume = getStoredObject("resumeData");
    const job = getStoredObject("jobData");
    const result = getStoredObject("matchResult");

    if (!resume || !job || !result) {
        document.getElementById("resultSummary").textContent =
            "No result available. Please complete the previous forms.";
    } else {
        const percentage = Math.max(0, Math.min(100, result.percentage));

        document.getElementById("matchPercentage").textContent =
            `${percentage}%`;

        document.getElementById("resultTitle").textContent =
            percentage >= 75 ? "Strong Skill Match" :
            percentage >= 40 ? "Moderate Skill Match" :
            "Low Skill Match";

        document.getElementById("resultSummary").textContent =
            `${result.matchedSkills.length} required skills matched out of ${
                result.matchedSkills.length + result.missingSkills.length
            } required skills.`;

        document.getElementById("resultName").textContent = resume.name;
        document.getElementById("resultJob").textContent = job.title;
        document.getElementById("resultCompany").textContent =
            job.company || "Not provided";

        const matchedList = document.getElementById("matchedSkills");
        const missingList = document.getElementById("missingSkills");

        matchedList.replaceChildren();
        missingList.replaceChildren();

        function addSkill(list, skill) {
            const item = document.createElement("li");
            item.textContent = skill;
            list.appendChild(item);
        }

        if (result.matchedSkills.length === 0) {
            addSkill(matchedList, "No matched skills");
        } else {
            result.matchedSkills.forEach(skill =>
                addSkill(matchedList, skill)
            );
        }

        if (result.missingSkills.length === 0) {
            addSkill(missingList, "No missing skills");
        } else {
            result.missingSkills.forEach(skill =>
                addSkill(missingList, skill)
            );
        }

        document.getElementById("scoreCircle").style.borderColor =
            percentage >= 75 ? "#bcebd3" :
            percentage >= 40 ? "#e7e5ff" : "#ffd6da";
    }
}


// SAVED JOBS PAGE
const jobsList = document.getElementById("jobsList");

if (jobsList) {
    const searchInput = document.getElementById("jobSearch");
    const addJobForm = document.getElementById("addJobForm");

    let allJobs = [];

    function renderJobs(jobs) {
        jobsList.replaceChildren();

        if (jobs.length === 0) {
            const message = document.createElement("p");
            message.textContent = "No jobs found.";
            jobsList.appendChild(message);
            return;
        }

        jobs.forEach(job => {
            const card = document.createElement("div");
            card.className = "job-card";

            const title = document.createElement("h3");
            title.textContent = job.jobTitle || "Untitled Job";

            const company = document.createElement("p");
            company.textContent =
                "Company: " + (job.companyName || "Not provided");

            const skills = document.createElement("p");
            skills.textContent =
                "Required Skills: " + (job.requiredSkills || "Not provided");

            const analyzeButton = document.createElement("button");
            analyzeButton.type = "button";
            analyzeButton.textContent = "Analyze This Job";

            analyzeButton.addEventListener("click", async function () {
                const resume = getStoredObject("resumeData");

                if (!resume || !resume.skills) {
                    alert("Please save your resume details first.");
                    window.location.href = "resume.html";
                    return;
                }

                analyzeButton.disabled = true;
                analyzeButton.textContent = "Analyzing...";

                try {
                    const response = await fetch(
                        `${API_BASE}/api/match-saved-job`,
                        {
                            method: "POST",
                            headers: getAuthHeaders(),
                            body: JSON.stringify({
                                jobId: Number(job.jobId)
                            })
                        }
                    );

                    const result = await response.json();

                    if (!response.ok) {
                        throw new Error(
                            result.error || "Could not analyze this job."
                        );
                    }

                    validateMatchResult(result);

                    const selectedJob = {
                        title: job.jobTitle,
                        company: job.companyName,
                        skills: job.requiredSkills
                    };

                    sessionStorage.setItem(
                        "selectedSavedJob",
                        JSON.stringify(job)
                    );

                    sessionStorage.setItem(
                        "jobData",
                        JSON.stringify(selectedJob)
                    );

                    sessionStorage.setItem(
                        "matchResult",
                        JSON.stringify(result)
                    );

                    window.location.href = "conclusion.html";

                } catch (error) {
                    alert(error.message);

                    analyzeButton.disabled = false;
                    analyzeButton.textContent = "Analyze This Job";
                }
            });

            card.append(title, company, skills, analyzeButton);
            jobsList.appendChild(card);
        });
    }


    function filterJobs() {
        const search = searchInput
            ? searchInput.value.trim().toLowerCase()
            : "";

        const filteredJobs = allJobs.filter(job =>
            String(job.jobTitle || "").toLowerCase().includes(search) ||
            String(job.companyName || "").toLowerCase().includes(search)
        );

        renderJobs(filteredJobs);
    }


    async function loadJobs() {
        jobsList.textContent = "Loading jobs...";

        try {
            const response = await fetch(`${API_BASE}/api/jobs`, {
                method: "GET",
                headers: getAuthHeaders()
            });

            if (!response.ok) {
                if (response.status === 401) {
                    throw new Error("Please log in again to view saved jobs.");
                }

                throw new Error("Could not load jobs.");
            }

            allJobs = await response.json();

            if (!Array.isArray(allJobs)) {
                throw new Error("Invalid jobs response.");
            }

            filterJobs();

        } catch (error) {
            jobsList.textContent = error.message;
        }
    }


    if (searchInput) {
        searchInput.addEventListener("input", filterJobs);
    }


    if (addJobForm) {
        addJobForm.addEventListener("submit", async function (event) {
            event.preventDefault();

            const job = {
                jobTitle: document.getElementById("newJobTitle").value.trim(),
                companyName: document.getElementById("newCompanyName").value.trim(),
                requiredSkills: document.getElementById("newRequiredSkills").value.trim()
            };

            if (!job.jobTitle || !job.companyName || !job.requiredSkills) {
                setMessage("addJobMessage", "Please fill in all job details.");
                return;
            }

            const button = addJobForm.querySelector("button");

            if (button) {
                button.disabled = true;
                button.textContent = "Adding...";
            }

            try {
                const response = await fetch(`${API_BASE}/api/jobs`, {
                    method: "POST",
                    headers: getAuthHeaders(),
                    body: JSON.stringify(job)
                });

                const result = await response.json();

                if (!response.ok) {
                    throw new Error(result.error || "Could not add job.");
                }

                addJobForm.reset();

                setMessage(
                    "addJobMessage",
                    "Job added successfully!",
                    false
                );

                await loadJobs();

            } catch (error) {
                setMessage("addJobMessage", error.message);

            } finally {
                if (button) {
                    button.disabled = false;
                    button.textContent = "Add Job";
                }
            }
        });
    }

    loadJobs();
}