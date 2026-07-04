package com.student.studentmanagement.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.studentmanagement.entity.Student;
import com.student.studentmanagement.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

 
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    
    @PostMapping("/bulk")
    public List<Student> createStudents(@RequestBody List<Student> students) {
        return service.saveStudents(students);
    }

   
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

   
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    
    @PatchMapping("/{id}/marks")
    public Student updateMarks(@PathVariable Long id,
                               @RequestParam Double marks) {
        return service.updateMarks(id, marks);
    }

   
    @PatchMapping("/{id}/attendance")
    public Student updateAttendance(@PathVariable Long id,
                                    @RequestParam Double attendance) {
        return service.updateAttendance(id, attendance);
    }

    @PatchMapping("/{id}/status")
    public Student updateStatus(@PathVariable Long id,
                                @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    @PatchMapping("/{id}/fees")
    public Student updateFees(@PathVariable Long id,
                              @RequestParam Boolean feesPaid) {
        return service.updateFees(id, feesPaid);
    }

    
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student deleted successfully";
    }

    
    @DeleteMapping
    public String deleteAllStudents() {
        service.deleteAllStudents();
        return "All students deleted successfully";
    }

    @GetMapping("/department/{department}")
    public List<Student> getDepartmentStudents(@PathVariable String department) {
        return service.getDepartmentStudents(department);
    }

    
    @GetMapping("/city/{city}")
    public List<Student> getCityStudents(@PathVariable String city) {
        return service.getCityStudents(city);
    }

    
    @GetMapping("/status/{status}")
    public List<Student> getStatusStudents(@PathVariable String status) {
        return service.getStatusStudents(status);
    }

   
    @GetMapping("/filter/marks")
    public List<Student> getMinimumMarks(@RequestParam Double minMarks) {
        return service.getMinimumMarks(minMarks);
    }

    
    @GetMapping("/filter/attendance")
    public List<Student> getAttendance(@RequestParam Double maxAttendance) {
        return service.getMaximumAttendance(maxAttendance);
    }

    @GetMapping("/filter/age")
    public List<Student> getAge(@RequestParam Integer minAge,
                                @RequestParam Integer maxAge) {
        return service.getAgeBetween(minAge, maxAge);
    }

    
    @GetMapping("/filter/fees-paid")
    public List<Student> getFeesPaidStudents() {
        return service.getFeesPaidStudents();
    }

    
    @GetMapping("/top-5")
    public List<Student> top5Students() {
        return service.top5Students();
    }

    
    @GetMapping("/top-10")
    public List<Student> top10Students() {
        return service.top10Students();
    }

    
    @GetMapping("/page")
    public Page<Student> page(@RequestParam int page,
                              @RequestParam int size) {
        return service.getStudentsPage(page, size);
    }

   
    @GetMapping("/sort/name")
    public List<Student> sortName(@RequestParam String direction) {
        return service.sortByName(direction);
    }

    
    @GetMapping("/sort/marks")
    public List<Student> sortMarks(@RequestParam String direction) {
        return service.sortByMarks(direction);
    }

    
    @GetMapping("/count")
    public Long totalStudents() {
        return service.totalStudents();
    }

    
    @GetMapping("/count/department/{department}")
    public Long countDepartment(@PathVariable String department) {
        return service.countDepartment(department);
    }

    
    @GetMapping("/count/status/{status}")
    public Long countStatus(@PathVariable String status) {
        return service.countStatus(status);
    }

    
    @GetMapping("/count/fees-paid")
    public Long countFeesPaid() {
        return service.countFeesPaid();
    }

  
    @GetMapping("/exists/{id}")
    public Boolean exists(@PathVariable Long id) {
        return service.studentExists(id);
    }

  
    @GetMapping("/multiple")
    public List<Student> multiple(@RequestParam List<Long> ids) {
        return service.getStudentsByIds(ids);
    }

   
    @GetMapping("/limit-by-department/{department}")
    public List<Student> limitDepartment(@PathVariable String department,
                                         @RequestParam int limit) {
        return service.limitDepartment(department, limit);
    }
}