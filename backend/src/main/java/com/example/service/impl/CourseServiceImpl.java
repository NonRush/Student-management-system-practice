package com.example.service.impl;

import com.example.DTO.StudentDTO;
import com.example.Repository.CourseRepository;
import com.example.Repository.StudentRepository;
import com.example.entity.Course;
import com.example.entity.Student;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.StudentMapper;
import com.example.service.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Transactional
    public void enrollStudentInCourse(Long studentId, Long courseId){
        Student student = studentRepository.findById(studentId).get();
        Course course = courseRepository.findById(courseId).get();
        student.getCourses().add(course);
        studentRepository.save(student);
    }


    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        Student student = StudentMapper.maptoStudent(studentDTO);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.maptoStudentDTO(savedStudent);
    }

    @Override
    public StudentDTO getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student is not exist with the given id" + studentId));
        return StudentMapper.maptoStudentDTO(student);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map((student) -> StudentMapper.maptoStudentDTO(student))
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student is not exist with the given id" + id));
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setEmail(studentDTO.getEmail());
        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.maptoStudentDTO(updatedStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student is not exist with the given id" + studentId));
        studentRepository.deleteById(studentId);

    }
}
