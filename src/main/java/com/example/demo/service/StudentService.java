package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final EntityManager entityManager;

    public List<Student> findByName(String name) {
        return studentRepository.findByName(name);
    }

    public List<Student> findOlderThan20() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Student> query = cb.createQuery(Student.class);
        Root<Student> root = query.from(Student.class);
        query.select(root).where(cb.greaterThan(root.get("age"), 20));
        return entityManager.createQuery(query).getResultList();
    }

    public List<Student> getAllWithCourses() {
        return studentRepository.findAllWithCourses();
    }

    public void createStudent(Student student) {
        studentRepository.save(student);
    }
}
