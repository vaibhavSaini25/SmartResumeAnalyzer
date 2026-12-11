package collections;

import java.util.*;

public class CollectionManager {

    // ArrayList
    private final List<String> candidateNames = new ArrayList<>();

    // LinkedList
    private final Queue<String> resumeQueue = new LinkedList<>();

    // HashSet
    private final Set<String> uniqueSkills = new HashSet<>();

    // LinkedHashSet
    private final Set<String> orderedSkills = new LinkedHashSet<>();

    // TreeSet
    private final Set<String> sortedSkills = new TreeSet<>();

    // HashMap
    private final Map<Integer, String> candidates = new HashMap<>();

    // LinkedHashMap
    private final Map<Integer, String> jobApplications =
            new LinkedHashMap<>();

    // TreeMap
    private final Map<Integer, String> candidateScores =
            new TreeMap<>();

    // Queue
    private final Queue<String> applicationQueue =
            new LinkedList<>();

    // Deque
    private final Deque<String> processingDeque =
            new ArrayDeque<>();

    // PriorityQueue
    private final PriorityQueue<Integer> priorityQueue =
            new PriorityQueue<>(Collections.reverseOrder());

    // Validate text
    private String validateText(String value, String fieldName) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty."
            );
        }

        return value.trim();
    }

    // Validate ID
    private void validateId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID must be greater than zero."
            );
        }
    }

    // Add candidate
    public void addCandidate(String name) {
        candidateNames.add(validateText(name, "Candidate name"));
    }

    // Add resume
    public void addResume(String resume) {
        resumeQueue.offer(validateText(resume, "Resume"));
    }

    // Add skills
    public void addSkill(String skill) {

        String validSkill = validateText(skill, "Skill");

        uniqueSkills.add(validSkill);
        orderedSkills.add(validSkill);
        sortedSkills.add(validSkill);
    }

    // Add candidate details
    public void addCandidateDetails(int id, String name) {

        validateId(id);

        candidates.put(
                id,
                validateText(name, "Candidate name")
        );
    }

    // Add job application
    public void addJobApplication(int id, String job) {

        validateId(id);

        jobApplications.put(
                id,
                validateText(job, "Job")
        );
    }

    // Add candidate score
    public void addCandidateScore(int id, String score) {

        validateId(id);

        candidateScores.put(
                id,
                validateText(score, "Candidate score")
        );
    }

    // Queue operation
    public void addApplication(String application) {

        applicationQueue.offer(
                validateText(application, "Application")
        );
    }

    // Process application
    public void processApplication() {

        String application = applicationQueue.poll();

        if (application == null) {
            System.out.println("No applications available.");
            return;
        }

        System.out.println("Processing: " + application);
    }

    // Deque operation
    public void addToDeque(String resume) {

        processingDeque.addFirst(
                validateText(resume, "Resume")
        );
    }

    // Process deque
    public void processDeque() {

        String resume = processingDeque.pollFirst();

        if (resume == null) {
            System.out.println("No resumes available.");
            return;
        }

        System.out.println("Processing Resume: " + resume);
    }

    // PriorityQueue operation
    public void addPriority(int score) {

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                    "Priority score must be between 0 and 100."
            );
        }

        priorityQueue.offer(score);
    }

    // Process highest priority
    public void processPriority() {

        Integer score = priorityQueue.poll();

        if (score == null) {
            System.out.println("No priority scores available.");
            return;
        }

        System.out.println("Highest Priority Score: " + score);
    }

    // Iterator traversal
    public void displayCandidatesUsingIterator() {

        Iterator<String> iterator = candidateNames.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // ListIterator traversal
    public void displayCandidatesUsingListIterator() {

        ListIterator<String> iterator =
                candidateNames.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // Sort candidates without changing original list
    public void sortCandidates() {

        List<String> sortedCandidates =
                new ArrayList<>(candidateNames);

        Collections.sort(sortedCandidates);

        System.out.println("Sorted Candidates: " + sortedCandidates);
    }

    // Sort candidates by name length
    public void sortCandidatesByLength() {

        List<String> sortedCandidates =
                new ArrayList<>(candidateNames);

        sortedCandidates.sort(
                Comparator.comparingInt(String::length)
        );

        System.out.println(
                "Candidates by Name Length: " + sortedCandidates
        );
    }

    // Display collections
    public void displayCollections() {

        System.out.println("\n===== ARRAYLIST =====");
        System.out.println(candidateNames);

        System.out.println("\n===== LINKEDLIST / RESUME QUEUE =====");
        System.out.println(resumeQueue);

        System.out.println("\n===== HASHSET =====");
        System.out.println(uniqueSkills);

        System.out.println("\n===== LINKEDHASHSET =====");
        System.out.println(orderedSkills);

        System.out.println("\n===== TREESET =====");
        System.out.println(sortedSkills);

        System.out.println("\n===== HASHMAP =====");
        System.out.println(candidates);

        System.out.println("\n===== LINKEDHASHMAP =====");
        System.out.println(jobApplications);

        System.out.println("\n===== TREEMAP =====");
        System.out.println(candidateScores);

        System.out.println("\n===== APPLICATION QUEUE =====");
        System.out.println(applicationQueue);

        System.out.println("\n===== DEQUE =====");
        System.out.println(processingDeque);

        System.out.println("\n===== PRIORITY QUEUE =====");
        System.out.println(priorityQueue);
    }

    // Main method
    public static void main(String[] args) {

        CollectionManager manager = new CollectionManager();

        manager.addCandidate("Vaibhav");
        manager.addCandidate("Aman");
        manager.addCandidate("Rahul");

        manager.addResume("Java Resume");
        manager.addResume("Python Resume");

        manager.addSkill("Java");
        manager.addSkill("Python");
        manager.addSkill("SQL");
        manager.addSkill("Java");

        manager.addCandidateDetails(101, "Vaibhav");
        manager.addCandidateDetails(102, "Aman");

        manager.addJobApplication(1, "Java Developer");
        manager.addJobApplication(2, "Python Developer");

        manager.addCandidateScore(101, "Vaibhav - 90%");
        manager.addCandidateScore(102, "Aman - 85%");

        manager.addApplication("Application 1");
        manager.addApplication("Application 2");

        manager.addToDeque("Resume 1");
        manager.addToDeque("Resume 2");

        manager.addPriority(85);
        manager.addPriority(95);
        manager.addPriority(75);

        manager.displayCollections();

        System.out.println("\n===== ITERATOR =====");
        manager.displayCandidatesUsingIterator();

        System.out.println("\n===== LIST ITERATOR =====");
        manager.displayCandidatesUsingListIterator();

        System.out.println("\n===== SORTING =====");
        manager.sortCandidates();
        manager.sortCandidatesByLength();

        System.out.println("\n===== QUEUE PROCESSING =====");
        manager.processApplication();

        System.out.println("\n===== DEQUE PROCESSING =====");
        manager.processDeque();

        System.out.println("\n===== PRIORITY PROCESSING =====");
        manager.processPriority();
    }
}