package in.nikhil.crudSpringBootDemo.service;

import in.nikhil.crudSpringBootDemo.entity.Student;
import in.nikhil.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    // CONSTRUCTOR
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // SERVICE TO CREATE A NEW STUDENT
    public Student createStudent(Student studentReq) {
        // SETTING is_deleted VALUE TO FALSE AS DEFAULT
        studentReq.setDeleted(false);
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    // SERVICE TO GET THE DETAILS OF A PARTICULAR STUDENT
    public Student getStudent(Long id) {

        // CHECK IF THE RECORD ALREADY EXISTS OR NOT
        Optional<Student> studentResponse = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(studentResponse.isPresent()) {
            return studentResponse.get();
        }
        return null;
    }

    // SERVICE TO FETCH THE LIST OF ALL STUDENTS
    public List<Student> getAllStudents() {
        List<Student> studentList = studentRepository.findByIsDeletedIsFalse();
        return studentList;
    }

    // SERVICE TO UPDATE STUDENT DETAILS
    public Student updateStudent(Long id, Student studentRequest) {

        // CHECK IF THE RECORD ALREADY EXISTS OR NOT
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setName(studentRequest.getName());
        studentToSave.setRollNo(studentRequest.getRollNo());
        studentToSave.setSubject(studentRequest.getSubject());
        studentToSave.setEmail(studentRequest.getEmail());
        studentToSave.setAge(studentRequest.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);
    }

    // SERVICE TO DELETE A RECORD
    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) {
            return false;
        }

        studentRepository.deleteById(id);

        return true;
    }

    // SERVICE TO DELETE STUDENT SOFTLY
    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if(existingStudent.isEmpty()) {
            return false;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }
}
