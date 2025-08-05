package com.SpringBootTestWithJunit5AndMockito.service.serviceImplementation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.SpringBootTestWithJunit5AndMockito.entity.Student;
import com.SpringBootTestWithJunit5AndMockito.repository.StudentRepository;
import com.SpringBootTestWithJunit5AndMockito.service.StudentService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;


public class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student student;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        student =Student.builder()
        .id(1L)
        .name("Siam")
        .age(20)
        .email("siam@gmail.com")
        .build();

    }

    @Test
    void testDeleteStudent() {

        doNothing().when(studentRepository).deleteById(1L);
        studentService.deleteStudent(1L);
        verify(studentRepository,times(1)).deleteById(1L);
    

    }

    @Test
    void testGetAllStudents() {

        when(studentRepository.findAll()).thenReturn(List.of(student));
        List<Student> students= studentService.getAllStudents();
        assertEquals(1, students.size());

    }

    @Test
    void testGetStudentById_Found() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        Student existingStudent=studentService.getStudentById(1L);
        assertEquals("Siam", existingStudent.getName());
    }

     @Test
    void testGetStudentById_NotFound() {
        when(studentRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class,() -> studentService.getStudentById(2L));

    }

    @Test
    void testSaveStudent() {

        when(studentRepository.save(any(Student.class))).thenReturn(student);
        Student savedStudent=studentService.saveStudent(student);
        assertNotNull(savedStudent);
        // assertEquals("Siam", null);
        assertEquals("Siam", savedStudent.getName());

    }

    @Test
    void testUpdateStudent() {
        Student updatedInfo = new Student(null, "Updated", "updated@example.com", 25); 
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentRepository.save(any(Student.class))).thenReturn(updatedInfo);
        Student updated = studentService.updateStudent(1L, updatedInfo);
        assertEquals("Updated", updated.getName());

    }
}
