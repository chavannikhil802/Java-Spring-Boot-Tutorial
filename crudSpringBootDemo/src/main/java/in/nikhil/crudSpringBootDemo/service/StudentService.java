package in.nikhil.crudSpringBootDemo.service;

import in.nikhil.crudSpringBootDemo.entity.Student;
import in.nikhil.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq) {
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResponse = studentRepository.findById(id);

        if(studentResponse.isPresent()) {
            return studentResponse.get();
        }
        return null;
    }
}
