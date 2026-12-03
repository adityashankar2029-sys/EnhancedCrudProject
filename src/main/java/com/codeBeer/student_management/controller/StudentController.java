package com.codeBeer.student_management.controller;
import com.codeBeer.student_management.entity.Student;
import com.codeBeer.student_management.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {

        this.studentService = studentService;
    }
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        Student createdStudent= studentService.createStudent(student);

        return ResponseEntity.ok(createdStudent);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> studentList= studentService.getAllStudents();
        return ResponseEntity.ok(studentList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
         Optional<Student> studentResp = studentService.getStudentById(id);
         if(studentResp.isPresent()) {
             return ResponseEntity.ok(studentResp.get());
         }
         else
             return null;
    }
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentReqUpdate)
    {
        Student updateResp= studentService.updateStudent(id, studentReqUpdate);

        if (updateResp==null)
        {
            return ResponseEntity.notFound().build();
        }
        else{
        return ResponseEntity.ok(updateResp);
         }
    }


    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
