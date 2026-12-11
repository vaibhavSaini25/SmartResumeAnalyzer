public interface ResumeProcessor {

    void processResume(Resume resume);

    void validateResume(Resume resume);

    void extractSkills(Resume resume);
}