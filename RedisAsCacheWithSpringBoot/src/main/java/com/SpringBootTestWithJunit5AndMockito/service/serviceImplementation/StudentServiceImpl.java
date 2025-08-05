package com.SpringBootTestWithJunit5AndMockito.service.serviceImplementation;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;

// service/impl/StudentServiceImpl.java

import org.springframework.stereotype.Service;

import com.SpringBootTestWithJunit5AndMockito.entity.Student;
import com.SpringBootTestWithJunit5AndMockito.repository.StudentRepository;
import com.SpringBootTestWithJunit5AndMockito.service.StudentService;

import java.util.List;
import java.util.Optional;

@Service
@Qualifier("StudentServiceImpl")
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    @Override
    @Cacheable(value="student", key="#id")
    // @Cacheable("students")
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }


    @Override
    //@CachePut will force Spring to update the cache with the method's return value — regardless of whether there’s an existing cache entry.
    @CachePut(value = "student", key = "#id")
    public Student updateStudent(Long id, Student student) {
        Optional<Student> isExisting = repository.findById(id);
        Student existing= isExisting.get();

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());
        return repository.save(existing);
    }

    @Override
    // @CacheEvict(value = "students")
    // if you want to clear it before the method runs
    // @CacheEvict(value = "products", key = "#id", beforeInvocation = true)
    // removed entire caches at once
    // @CacheEvict(value = "products", allEntries = true)
    @CacheEvict(value="student", key="#id")
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
