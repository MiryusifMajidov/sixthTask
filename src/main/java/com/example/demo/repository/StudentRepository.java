package com.example.demo.repository;

import com.example.demo.model.Student;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByName(@Param("name") String name);

    @EntityGraph(attributePaths = {"courses"})
    @Query("SELECT s FROM Student s")
    List<Student> findAllWithCourses();
}
