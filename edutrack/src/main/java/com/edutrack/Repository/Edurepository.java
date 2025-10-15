package com.edutrack.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edutrack.Model.Students;

@Repository
public interface Edurepository extends JpaRepository<Students,Long>{
    Optional<Students>findByRollnumber(String rollnumber);
    void save(double cgpa);
} 
