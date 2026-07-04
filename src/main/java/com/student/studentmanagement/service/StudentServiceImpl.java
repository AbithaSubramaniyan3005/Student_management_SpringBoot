package com.student.studentmanagement.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.student.studentmanagement.entity.Student;
import com.student.studentmanagement.repository.StudentRepository;

@Service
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
    public List<Student> saveStudents(List<Student> students) {
        return repository.saveAll(students);
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());
        existing.setGender(student.getGender());
        existing.setDepartment(student.getDepartment());
        existing.setMarks(student.getMarks());
        existing.setAttendancePercentage(student.getAttendancePercentage());
        existing.setFeesPaid(student.getFeesPaid());
        existing.setStatus(student.getStatus());
        existing.setCity(student.getCity());
        existing.setPhoneNumber(student.getPhoneNumber());

        return repository.save(existing);
    }

    @Override
    public Student updateMarks(Long id, Double marks) {

        Student student = repository.findById(id).orElse(null);

        if (student == null)
            return null;

        student.setMarks(marks);

        return repository.save(student);
    }

    @Override
    public Student updateAttendance(Long id, Double attendance) {

        Student student = repository.findById(id).orElse(null);

        if (student == null)
            return null;

        student.setAttendancePercentage(attendance);

        return repository.save(student);
    }

    @Override
    public Student updateStatus(Long id, String status) {

        Student student = repository.findById(id).orElse(null);

        if (student == null)
            return null;

        student.setStatus(status);

        return repository.save(student);
    }

    @Override
    public Student updateFees(Long id, Boolean feesPaid) {

        Student student = repository.findById(id).orElse(null);

        if (student == null)
            return null;

        student.setFeesPaid(feesPaid);

        return repository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteAllStudents() {
        repository.deleteAll();
    }

    @Override
    public List<Student> getDepartmentStudents(String department) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    @Override
    public List<Student> getCityStudents(String city) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getCity() != null)
                .filter(s -> s.getCity().equalsIgnoreCase(city))
                .toList();
    }

    @Override
    public List<Student> getStatusStudents(String status) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getStatus().equalsIgnoreCase(status))
                .toList();
    }

    @Override
    public List<Student> getMinimumMarks(Double marks) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getMarks() >= marks)
                .toList();
    }

    @Override
    public List<Student> getMaximumAttendance(Double attendance) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getAttendancePercentage() <= attendance)
                .toList();
    }

    @Override
    public List<Student> getAgeBetween(Integer minAge, Integer maxAge) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getAge() >= minAge && s.getAge() <= maxAge)
                .toList();
    }

    @Override
    public List<Student> getFeesPaidStudents() {

        return repository.findAll()
                .stream()
                .filter(Student::getFeesPaid)
                .toList();
    }

    @Override
    public List<Student> top5Students() {

        return repository.findAll()
                .stream()
                .sorted(Comparator.comparing(Student::getMarks).reversed())
                .limit(5)
                .toList();
    }

    @Override
    public List<Student> top10Students() {

        return repository.findAll()
                .stream()
                .sorted(Comparator.comparing(Student::getMarks).reversed())
                .limit(10)
                .toList();
    }

    @Override
    public Page<Student> getStudentsPage(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findAll(pageable);
    }

    @Override
    public List<Student> sortByName(String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by("name").descending()
                : Sort.by("name").ascending();

        return repository.findAll(sort);
    }

    @Override
    public List<Student> sortByMarks(String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by("marks").descending()
                : Sort.by("marks").ascending();

        return repository.findAll(sort);
    }

    @Override
    public Long totalStudents() {
        return repository.count();
    }

    @Override
    public Long countDepartment(String department) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .count();
    }

    @Override
    public Long countStatus(String status) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getStatus().equalsIgnoreCase(status))
                .count();
    }

    @Override
    public Long countFeesPaid() {

        return repository.findAll()
                .stream()
                .filter(Student::getFeesPaid)
                .count();
    }

    @Override
    public Boolean studentExists(Long id) {
        return repository.existsById(id);
    }

    @Override
    public List<Student> getStudentsByIds(List<Long> ids) {
        return repository.findAllById(ids);
    }

    @Override
    public List<Student> limitDepartment(String department, int limit) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .limit(limit)
                .toList();
    }
}