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
            student.setDeleted(false);

            return studentRepository.save(student);
        }

        public List<Student> getAllStudents() {

            return studentRepository.findByDeletedIsFalse();
        }

        public Optional<Student> getStudentById(Long id) {

            return studentRepository.findByIdAndDeletedIsFalse(id);
        }

        public Student updateStudent(Long id, Student studentReqUpdate){
            Optional<Student> updateResp = studentRepository.findByIdAndDeletedIsFalse(id);
            if(updateResp.isEmpty())
            {
                return null;
            }
            else
            {
                Student studentToUpdate = updateResp.get();
                studentToUpdate.setAge(studentReqUpdate.getAge());
                studentToUpdate.setEmail(studentReqUpdate.getEmail());
                studentToUpdate.setName(studentReqUpdate.getName());
                studentToUpdate.setRollNo(studentReqUpdate.getRollNo());
                studentToUpdate.setDeleted(false);

                return studentRepository.save(studentToUpdate);
            }

        }

        public Boolean deleteStudent(Long id) {
            Boolean isPresent = studentRepository.existsById(id);
            if(!isPresent)
            {
                return false;
            }
            else{
                studentRepository.deleteById(id);
                return true;
            }
        }

        public Boolean softDelete(Long id)
        {
           Optional<Student> soft_deleted = studentRepository.findByIdAndDeletedIsFalse(id);
           if(soft_deleted.isEmpty())
           {
               return false;
           }
           else{
               Student toSoftDelete = soft_deleted.get();
               toSoftDelete.setDeleted(true);
               studentRepository.save(toSoftDelete);
               return true;

           }

        }


}
