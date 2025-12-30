package com.school.app;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService studentService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1);
        student.setName("John");
    }

    @Test
    void testAddStudent() {
        when(repository.save(student)).thenReturn(student);

        Student savedStudent = studentService.addStudent(student);

        assertNotNull(savedStudent);
        assertEquals("John", savedStudent.getName());
        verify(repository, times(1)).save(student);
    }

    @Test
    void testFetchAllStudent() {
        List<Student> students = Arrays.asList(student, new Student());

        when(repository.findAll()).thenReturn(students);

        List<Student> result = studentService.fetchAllStudent();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testFetchStudentById() {
        when(repository.findById(1)).thenReturn(Optional.of(student));

        Optional<Student> result = studentService.fetchStudentById(1);

        assertTrue(result.isPresent());
        assertEquals("John", result.get().getName());
        verify(repository, times(1)).findById(1);
    }

    @Test
    void testUpdateStudent() {
        when(repository.save(student)).thenReturn(student);

        Student updatedStudent = studentService.updateStudent(student);

        assertNotNull(updatedStudent);
        verify(repository, times(1)).save(student);
    }

    @Test
    void testDeleteStudent() {
        doNothing().when(repository).deleteById(1);

        studentService.deleteStudent(1);

        verify(repository, times(1)).deleteById(1);
    }
}
