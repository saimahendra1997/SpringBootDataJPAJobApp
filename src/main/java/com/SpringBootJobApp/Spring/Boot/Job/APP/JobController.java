package com.SpringBootJobApp.Spring.Boot.Job.APP;


import com.SpringBootJobApp.Spring.Boot.Job.APP.model.JobPost;
import com.SpringBootJobApp.Spring.Boot.Job.APP.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000/")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("jobPosts")
    @ResponseBody
    public List<JobPost> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    @ResponseBody
    public JobPost getJob(@PathVariable int postId) {
        return jobService.getJobById(postId);
    }

    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost) {
        jobService.addJob(jobPost);
        return jobService.getJobById(jobPost.getPostId());
    }


    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost) {
        jobService.updateJob(jobPost);
        return jobService.getJobById(jobPost.getPostId());
    }


    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable int postId) {
        jobService.deleteJob(postId);
        return "Deleted Job with id " + postId;
    }


    // Content Negotiation

    //    Jackson who is responsible to convert your objects, the Java objects, into JSON. And of course this is not the only library available, but spring uses Jackson by default.

//        @GetMapping( path = "jobPost/{postId}", produces = "application/json")
//        @ResponseBody
//        public JobPost getJob(@PathVariable int postId)
//        {
//            return jobService.getJobById(postId);
//        }

    //    @PostMapping(path = "jobPost", consumes = {"application/xml"})
    //    public JobPost addJob(@RequestBody JobPost jobPost)
    //    {
    //        jobService.addJob(jobPost);
    //        return jobService.getJobById(jobPost.getPostId());
    //    }


    /**
     * Save a job (sets saved = true). Returns updated JobPost or 404 if not found.
     */
    @PostMapping("jobPost/{postId}/save")
    public ResponseEntity<JobPost> saveJob(@PathVariable int postId) {
        return jobService.saveJob(postId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Remove saved status from a job. Returns:
     * - 200 + message on success
     * - 400 if job was not saved
     * - 404 if job not found
     */
    @DeleteMapping("jobPost/{postId}/save")
    public ResponseEntity<String> removeSavedJob(@PathVariable int postId) {
        String result = jobService.removeSavedJob(postId);
        return switch (result) {
            case "success" -> ResponseEntity.ok("unsaved");
            case "not_saved" -> ResponseEntity.badRequest().body("job_not_saved");
            default -> ResponseEntity.status(404).body("not_found");
        };
    }

    /**
     * Get all applied jobs (applied == true)
     */
    @GetMapping("jobPosts/applied")
    public List<JobPost> getAppliedJobs() {
        return jobService.getAppliedJobs();
    }

    /**
     * Get all saved jobs (saved == true)
     */
    @GetMapping("jobPosts/saved")
    public List<JobPost> getSavedJobs() {
        return jobService.getSavedJobs();
    }

    @GetMapping("loadPosts")
    public String loadData() {
        jobService.loadJobPosts();
        return "Loaded Job Posts";
    }


    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> getJobsByKeyword(@PathVariable String keyword)
    {
        return jobService.searchByKeyword(keyword);
    }
}