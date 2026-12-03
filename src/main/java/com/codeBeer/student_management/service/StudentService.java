package com.codeBeer.student_management.service;

import com.codeBeer.student_management.entity.Student;
import com.codeBeer.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

    @Service
    public class StudentService {

        private final StudentRepository studentRepository;

        public StudentService(StudentRepository studentRepository) {

            this.studentRepository = studentRepository;
        }

        public Student createStudent(Student student) {

            return studentRepository.save(student);
        }

        public List<Student> getAllStudents() {

            return studentRepository.findAll();
        }

        public Optional<Student> getStudentById(Long id) {

            return studentRepository.findById(id);
        }

        public Student updateStudent(Long id, Student studentReqUpdate){
            Optional<Student> updateResp = studentRepository.findById(id);
            if(updateResp.isEmpty())
            {
                return null;
            }
            else
            {
                Student studentToUpdate = updateResp.get();
                studentToUpdate.setAge(studentReqUpdate.getAge());
                studentToUpdate.setEmail(studentReqUpdate.getEmail());
                studentToUpdate.setId(studentReqUpdate.getId());
                studentToUpdate.setName(studentReqUpdate.getName());
                studentToUpdate.setRollNo(studentReqUpdate.getRollNo());

                return studentRepository.save(studentToUpdate);
            }

        }

        public void deleteStudent(Long id) {

            studentRepository.deleteById(id);
        }


}
