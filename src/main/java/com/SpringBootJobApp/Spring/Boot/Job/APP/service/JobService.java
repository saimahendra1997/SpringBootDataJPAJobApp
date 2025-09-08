package com.SpringBootJobApp.Spring.Boot.Job.APP.service;

import com.SpringBootJobApp.Spring.Boot.Job.APP.model.JobPost;
import com.SpringBootJobApp.Spring.Boot.Job.APP.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    public JobRepo repo;

    public void loadJobPosts() {
        // ArrayList to store JobPost objects
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(
                new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                        List.of("Core Java", "J2EE", "Spring Boot", "Hibernate"), true, true),

                new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
                        List.of("HTML", "CSS", "JavaScript", "React"), false, false),

                new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                        List.of("Python", "Machine Learning", "Data Analysis"), false, false),

                new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
                        List.of("Networking", "Cisco", "Routing", "Switching"),true, true),

                new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
                        List.of("iOS Development", "Android Development", "Mobile App"), false, false)
        ));
        repo.saveAll(jobs);
    }

    // method to add a jobPost
    public void addJob(JobPost jobPost) {
        repo.save(jobPost);
    }

//  method to return all JobPosts
    public List<JobPost> getAllJobs() {
       return  repo.findAll();
    }

    public JobPost getJobById(int jobId) {
        return repo.findById(jobId).orElse(new JobPost());
    }

//    public Optional<JobPost> getJobById(int jobId) {
//        return repo.findById(jobId);
//    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int jobId) {
        repo.deleteById(jobId);
    }

    /**
     * Mark job as saved (saved = true). Returns the saved JobPost if found, otherwise empty.
     */
    public Optional<JobPost> saveJob(int jobId) {
        return repo.findById(jobId)
                .map(j -> {
                    j.setSaved(true);
                    return repo.save(j);
                });
    }

    /**
     * Remove saved status. Returns:
     *  - "success" if unset,
     *  - "not_saved" if it existed but wasn't saved,
     *  - "not_found" if job does not exist.
     */
    public String removeSavedJob(int jobId) {
        Optional<JobPost> opt = repo.findById(jobId);
        if (opt.isEmpty()) return "not_found";

        JobPost job = opt.get();
        if (!job.isSaved()) return "not_saved";

        job.setSaved(false);
        repo.save(job);
        return "success";
    }

    /**
     * List all jobs where applied == true
     */
    public List<JobPost> getAppliedJobs() {
        return repo.findByAppliedTrue();
    }

    /**
     * List all jobs where saved == true
     */
    public List<JobPost> getSavedJobs() {
        return repo.findBySavedTrue();
    }

    public List<JobPost> searchByKeyword(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContainingIgnoreCase(keyword, keyword);
    }
}
