package collections;

import java.util.*;

public class CollectionManager {

    // ArrayList
    private final ArrayList<String> candidateNames = new ArrayList<>();

    // LinkedList
    private final LinkedList<String> resumeQueue = new LinkedList<>();

    // HashSet
    private final HashSet<String> uniqueSkills = new HashSet<>();

    // LinkedHashSet
    private final LinkedHashSet<String> orderedSkills = new LinkedHashSet<>();

    // TreeSet
    private final TreeSet<String> sortedSkills = new TreeSet<>();

    // HashMap
    private final HashMap<Integer, String> candidates = new HashMap<>();

    // LinkedHashMap
    private final LinkedHashMap<Integer, String> jobApplications =
            new LinkedHashMap<>();

    // TreeMap
    private final TreeMap<Integer, String> candidateScores = new TreeMap<>();

    // Queue
    private final Queue<String> applicationQueue = new LinkedList<>();

    // Deque
    private final Deque<String> processingDeque = new ArrayDeque<>();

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

    // Add candidate
    public void addCandidate(String name) {
        candidateNames.add(validateText(name, "Candidate name"));
    }

    // Add resume
    public void addResume(String resume) {
        resumeQueue.add(validateText(resume, "Resume"));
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

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Candidate ID must be positive."
            );
        }

        candidates.put(id, validateText(name, "Candidate name"));
    }

    // Add job application
    public void addJobApplication(int id, String job) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Application ID must be positive."
            );
        }

        jobApplications.put(id, validateText(job, "Job"));
    }

    // Add candidate score
    public void addCandidateScore(int id, String score) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Candidate ID must be positive."
            );
        }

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

    // PriorityQueue operation
    public void addPriority(int score) {

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                    "Score must be between 0 and 100."
            );
        }

        priorityQueue.offer(score);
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

    // Sort candidates alphabetically
    public void sortCandidates() {

        Collections.sort(candidateNames);

        System.out.println(
                "Sorted Candidates: " + candidateNames
        );
    }

    // Sort candidates by name length
    public void sortCandidatesByLength() {

        candidateNames.sort(
                Comparator.comparingInt(String::length)
                          .thenComparing(Comparator.naturalOrder())
        );

        System.out.println(
                "Candidates by Name Length: " + candidateNames
        );
    }

    // Display collections
    public void displayCollections() {

        System.out.println("\n===== ARRAYLIST =====");
        System.out.println(candidateNames);

        System.out.println("\n===== LINKEDLIST =====");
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

        System.out.println("\n===== QUEUE =====");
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
        manager.processApplication();
        manager.processApplication();
    }
}