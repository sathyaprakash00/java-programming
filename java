package san;
import java.util.*;
import java.util.stream.Collectors;
// --- 1. Classes ---
/**
* Represents a job posting.
* Demonstrates encapsulation with private fields.
*/
class Job {
 private String jobId;
 private String title;
 private String department;
 private String location;
 private String status;
 private static int jobCount = 0; // Static variable
 /**
 * Constructor for Job.
 */
 public Job(String title, String department, String location) {
 this.jobId = "JOB-" + (++jobCount);
 this.title = title;
 this.department = department;
 this.location = location;
 this.status = "Open";
 }
 // At least 5 methods, including getters/setters.
 public String getJobId() { return jobId; }
 public String getTitle() { return title; }
 public String getDepartment() { return department; }
 public String getLocation() { return location; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status = status; }
 @Override
 public String toString() {
 return "Job{" +
 "id='" + jobId + '\'' +
 ", title='" + title + '\'' +
 ", dept='" + department + '\'' +
 ", loc='" + location + '\'' +
 ", status='" + status + '\'' +
 '}';
 }
}
/**
* Represents an applicant.
* Demonstrates encapsulation and polymorphism.
*/
class Applicant {
 private String appId;
 private String name;
 private String email;
 protected int experience; // Protected for inheritance
 private List<String> skills;
 private static int applicantCount = 0;
 public Applicant(String name, String email, int experience, List<String> skills) {
 this.appId = "APP-" + (++applicantCount);
 this.name = name;
 this.email = email;
 this.experience = experience;
 this.skills = skills;
 }
 // At least 5 methods, including getters/setters.
 public String getAppId() { return appId; }
 public String getName() { return name; }
 public String getEmail() { return email; }
 public int getExperience() { return experience; }
 public List<String> getSkills() { return skills; }
 /**
 * A method to evaluate the applicant's score.
 * Overridden in specialized subclasses.
 */
 public int evaluate() {
 return experience * 10;
 }
 @Override
 public String toString() {
 return "Applicant{" +
 "id='" + appId + '\'' +
 ", name='" + name + '\'' +
 ", exp=" + experience +
 ", skills=" + skills +
 '}';
 }
}
/**
* Demonstrates inheritance.
* Specialization for technical applicants.
*/
class TechApplicant extends Applicant {
 private String techStack;
 public TechApplicant(String name, String email, int experience, List<String> skills, String 
techStack) {
 super(name, email, experience, skills);
 this.techStack = techStack;
 }
 // Method overriding: a custom evaluate for tech roles.
 @Override
 public int evaluate() {
 // Higher score for tech applicants with more experience and a specific tech stack.
 return super.evaluate() * 2 + (techStack.contains("Java") ? 50 : 0);
 }
 public String getTechStack() { return techStack; }
 
 @Override
 public String toString() {
 return "TechApplicant{" +
 "id='" + super.getAppId() + '\'' +
 ", name='" + super.getName() + '\'' +
 ", exp=" + super.getExperience() +
 ", skills=" + super.getSkills() +
 ", techStack='" + techStack + '\'' +
 '}';
 }
}
/**
* Demonstrates inheritance.
* Specialization for non-technical applicants.
*/
class NonTechApplicant extends Applicant {
 private String domainExpertise;
 public NonTechApplicant(String name, String email, int experience, List<String> skills, String 
domainExpertise) {
 super(name, email, experience, skills);
 this.domainExpertise = domainExpertise;
 }
 
 // Method overriding: a custom evaluate for non-tech roles.
 @Override
 public int evaluate() {
 // Score based on a different formula.
 return super.evaluate() + (domainExpertise.contains("Marketing") ? 30 : 0);
 }
 
 public String getDomainExpertise() { return domainExpertise; }
 
 @Override
 public String toString() {
 return "NonTechApplicant{" +
 "id='" + super.getAppId() + '\'' +
 ", name='" + super.getName() + '\'' +
 ", exp=" + super.getExperience() +
 ", skills=" + super.getSkills() +
 ", domain='" + domainExpertise + '\'' +
 '}';
 }
}
/**
* Represents a single application for a job.
* Demonstrates encapsulation.
*/
class Application {
 private static int applicationCount = 0;
 private String applicationId;
 private Applicant applicant;
 private Job job;
 private String stage;
 private int score;
 private String remarks;
 
 public Application(Applicant applicant, Job job) {
 this.applicationId = "APP_ID-" + (++applicationCount);
 this.applicant = applicant;
 this.job = job;
 this.stage = "Applied"; // Initial stage
 this.score = applicant.evaluate(); // Initial score
 this.remarks = "Initial application";
 }
 // At least 5 methods, including getters/setters.
 public String getApplicationId() { return applicationId; }
 public Applicant getApplicant() { return applicant; }
 public Job getJob() { return job; }
 public String getStage() { return stage; }
 public int getScore() { return score; }
 public String getRemarks() { return remarks; }
 
 // Advance the hiring stage
 public void advanceStage(String nextStage, String newRemarks) {
 this.stage = nextStage;
 this.remarks = newRemarks;
 System.out.println("Application " + applicationId + " for " + applicant.getName() + " 
advanced to stage: " + nextStage);
 }
 // Re-evaluate score
 public void reEvaluateScore(int newScore) {
 this.score = newScore;
 this.remarks = "Score updated to " + newScore;
 }
 @Override
 public String toString() {
 return "Application{" +
 "id='" + applicationId + '\'' +
 ", applicant=" + applicant.getName() +
 ", job=" + job.getTitle() +
 ", stage='" + stage + '\'' +
 ", score=" + score +
 ", remarks='" + remarks + '\'' +
 '}';
 }
}
/**
* The core service to manage the ATS.
* Demonstrates method overloading, polymorphism, and encapsulation.
*/
class ATSService {
 private Map<String, Job> jobs;
 private Map<String, Applicant> applicants;
 private List<Application> applications;
 public ATSService() {
 this.jobs = new HashMap<>();
 this.applicants = new HashMap<>();
 this.applications = new ArrayList<>();
 }
 // Method to post a new job.
 public void postJob(Job job) {
 jobs.put(job.getJobId(), job);
 System.out.println("New job posted: " + job.getTitle());
 }
 // Method to add a new applicant.
 public void addApplicant(Applicant applicant) {
 applicants.put(applicant.getAppId(), applicant);
 System.out.println("New applicant added: " + applicant.getName());
 }
 // Method to accept an application.
 public Application apply(String appId, String jobId) {
 if (!applicants.containsKey(appId) || !jobs.containsKey(jobId)) {
 System.out.println("Invalid applicant or job ID.");
 return null;
 }
 Application newApplication = new Application(applicants.get(appId), jobs.get(jobId));
 applications.add(newApplication);
 System.out.println("Application submitted for " + applicants.get(appId).getName() + " for job 
" + jobs.get(jobId).getTitle());
 return newApplication;
 }
 // Polymorphism: process all applicants regardless of their specific type.
 public void screenAllApplicants() {
 System.out.println("\n--- Screening all applicants ---");
 for (Application app : applications) {
 app.getApplicant().evaluate(); // Polymorphic call
 }
 }
 // Method overloading: search applicants by skill.
 public List<Applicant> searchApplicants(String skill) {
 System.out.println("Searching for applicants with skill: " + skill);
 return applicants.values().stream()
 .filter(a -> a.getSkills().contains(skill))
 .collect(Collectors.toList());
 }
 // Method overloading: search applicants by experience.
 public List<Applicant> searchApplicants(int experience) {
 System.out.println("Searching for applicants with experience > " + experience + " years");
 return applicants.values().stream()
 .filter(a -> a.getExperience() > experience)
 .collect(Collectors.toList());
 }
 // Method to rank applicants by score for a specific job.
 public List<Application> rankByScore(String jobId) {
 System.out.println("\n--- Ranking applicants for job " + jobs.get(jobId).getTitle() + " ---");
 return applications.stream()
 .filter(app -> app.getJob().getJobId().equals(jobId))
 .sorted(Comparator.comparingInt(Application::getScore).reversed())
 .collect(Collectors.toList());
 }
 public List<Application> getApplications() {
 return applications;
 }
}
/**
* Main class to demonstrate the ATS.
*/
public class Main{
 public static void main(String[] args) {
 ATSService atsService = new ATSService();
 // 1. Post jobs
 Job javaDevJob = new Job("Java Developer", "Software Engineering", "Bangalore");
 Job hrManagerJob = new Job("HR Manager", "Human Resources", "Mumbai");
 atsService.postJob(javaDevJob);
 atsService.postJob(hrManagerJob);
 // 2. Add applicants (demonstrating Inheritance)
 Applicant tech1 = new TechApplicant("Alice", "alice@email.com", 5, Arrays.asList("Java", 
"Spring", "SQL"), "Java");
 Applicant tech2 = new TechApplicant("Bob", "bob@email.com", 8, Arrays.asList("Python", 
"Django", "AWS"), "Python");
 Applicant nonTech1 = new NonTechApplicant("Charlie", "charlie@email.com", 10, 
Arrays.asList("Leadership", "Communication"), "Marketing");
 atsService.addApplicant(tech1);
 atsService.addApplicant(tech2);
 atsService.addApplicant(nonTech1);
 // 3. Accept applications
 Application app1 = atsService.apply(tech1.getAppId(), javaDevJob.getJobId());
 Application app2 = atsService.apply(tech2.getAppId(), javaDevJob.getJobId());
 Application app3 = atsService.apply(nonTech1.getAppId(), hrManagerJob.getJobId());
 // 4. Advance stages
 if (app1 != null) {
 System.out.println("\n--- Advancing Application Stages ---");
 app1.advanceStage("Screening", "Initial review passed.");
 app1.advanceStage("Interview", "Scheduled first interview.");
 }
 // 5. Demonstrate Method Overloading
 System.out.println("\n--- Searching Applicants (Method Overloading) ---");
 List<Applicant> javaApplicants = atsService.searchApplicants("Java");
 System.out.println("Java Applicants found: " + javaApplicants);
 List<Applicant> expApplicants = atsService.searchApplicants(7);
 System.out.println("Applicants with >7 years exp found: " + expApplicants);
 // 6. Demonstrate Polymorphism and Ranking
 System.out.println("\n--- Processing and Ranking Candidates ---");
 atsService.screenAllApplicants(); // Polymorphic call to evaluate()
 
 // Print job pipeline and top candidates
 System.out.println("\n--- Job Pipeline for " + javaDevJob.getTitle() + " ---");
 atsService.getApplications().stream()
 .filter(app -> app.getJob().equals(javaDevJob))
 .forEach(System.out::println);
 List<Application> rankedCandidates = atsService.rankByScore(javaDevJob.getJobId());
 System.out.println("\nTop candidates for " + javaDevJob.getTitle() + " (ranked by score):");
 rankedCandidates.forEach(app -> System.out.println(app.getApplicant().getName() + " -
Score: " + app.getScore() + " - Stage: " + app.getStage()));
 }
}
