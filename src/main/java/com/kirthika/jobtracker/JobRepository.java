package com.kirthika.jobtracker;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByCompanyContainingIgnoreCaseAndStatusContaining(
            String company, String status);

    long countByStatus(String status);
}
