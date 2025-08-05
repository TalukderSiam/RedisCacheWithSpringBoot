package com.SpringBootTestWithJunit5AndMockito.service.serviceImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;

// service/impl/StudentServiceImpl.java

import org.springframework.stereotype.Service;

import com.SpringBootTestWithJunit5AndMockito.entity.Student;
import com.SpringBootTestWithJunit5AndMockito.repository.StudentRepository;
import com.SpringBootTestWithJunit5AndMockito.service.StudentService;

import jakarta.annotation.PostConstruct;

import java.util.List;
import java.util.Optional;

@Service
@Qualifier("StudentServiceImplWithCacheManager")
public class StudentServiceImplWithCacheManager implements StudentService {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private CacheManager cacheManager;

    // @Autowired
    //@Autowired does not work like this on assignment statements.It is wrong
    // private Cache studentCache = cacheManager.getCache("studentCacheManager");

      private Cache studentCache;

      @PostConstruct
    public void init() {
        studentCache = cacheManager.getCache("studentCacheManager");
    }


    @Override
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    @Override

    // @Cacheable("students")
    public Student getStudentById(Long id) {

        if (studentCache != null) {
            Student savedStudentCache = studentCache.get(id, Student.class);
            if (savedStudentCache != null) {
                return savedStudentCache;
            }
        }

        // return repository.findById(id)
        // .orElseThrow(() -> new RuntimeException("Student not found"));

        Optional<Student> isExitStudent = repository.findById(id);

        if (isExitStudent.get() != null && studentCache != null) {
            studentCache.put(id, isExitStudent.get());
        }
        return isExitStudent.get();
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    // @CachePut will force Spring to update the cache with the method's return
    // value — regardless of whether there’s an existing cache entry.
    // @CachePut(value = "student", key = "#id")
    public Student updateStudent(Long id, Student student) {
        Optional<Student> isExisting = repository.findById(id);
        Student existing = isExisting.get();

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());

         if (studentCache != null) {
            studentCache.put(id, existing); // update cache manually
        }

        return repository.save(existing);
    }

    @Override
    // @CacheEvict(value = "students")
    // if you want to clear it before the method runs
    // @CacheEvict(value = "products", key = "#id", beforeInvocation = true)
    // removed entire caches at once
    // @CacheEvict(value = "products", allEntries = true)
    // @CacheEvict(value = "student", key = "#id")
    public void deleteStudent(Long id) {
        repository.deleteById(id);

        if (studentCache != null) {
            studentCache.evict(id);
        }
    }
}
