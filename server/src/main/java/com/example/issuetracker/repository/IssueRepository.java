package com.example.issuetracker.repository;

import com.example.issuetracker.entity.Issue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    @Query("select i from Issue i where (:q is null or lower(i.title) like lower(concat('%',:q,'%')) or lower(i.description) like lower(concat('%',:q,'%'))) and (:status is null or i.status = :status) and (:priority is null or i.priority = :priority)")
    Page<Issue> search(@Param("q") String q, @Param("status") String status, @Param("priority") String priority, Pageable pageable);
}

