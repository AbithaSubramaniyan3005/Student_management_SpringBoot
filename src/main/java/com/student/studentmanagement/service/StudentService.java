package com.student.studentmanagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.student.studentmanagement.entity.Student;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> saveStudents(List<Student> students);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student student);

    Student updateMarks(Long id, Double marks);

    Student updateAttendance(Long id, Double attendance);

    Student updateStatus(Long id, String status);

    Student updateFees(Long id, Boolean feesPaid);

    void deleteStudent(Long id);

    void deleteAllStudents();

    List<Student> getDepartmentStudents(String department);

    List<Student> getCityStudents(String city);

    List<Student> getStatusStudents(String status);

    List<Student> getMinimumMarks(Double marks);

    List<Student> getMaximumAttendance(Double attendance);

    List<Student> getAgeBetween(Integer minAge, Integer maxAge);

    List<Student> getFeesPaidStudents();

    List<Student> top5Students();

    List<Student> top10Students();

    Page<Student> getStudentsPage(int page, int size);

    List<Student> sortByName(String direction);

    List<Student> sortByMarks(String direction);

    Long totalStudents();

    Long countDepartment(String department);

    Long countStatus(String status);

    Long countFeesPaid();

    Boolean studentExists(Long id);

    List<Student> getStudentsByIds(List<Long> ids);

    List<Student> limitDepartment(String department, int limit);
}