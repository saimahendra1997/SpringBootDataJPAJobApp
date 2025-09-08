package com.SpringBootJobApp.Spring.Boot.Job.APP.repo;

import com.SpringBootJobApp.Spring.Boot.Job.APP.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    List<JobPost> findByAppliedTrue();
    List<JobPost> findBySavedTrue();
    List<JobPost> findByPostProfileContainingOrPostDescContainingIgnoreCase(String postProfile, String postDesc);
}
