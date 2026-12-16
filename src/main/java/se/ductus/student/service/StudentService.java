package se.ductus.student.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import se.ductus.student.dto.Student;
import se.ductus.student.repository.StudentRepository;

import java.util.List;

@ApplicationScoped
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents() {
        return studentRepository.listAll()
                .stream()
                .map(entity -> new Student(
                        entity.id,
                        entity.name,
                        entity.isActive
                ))
                .toList();
    }

    @Transactional
    public boolean deactivateStudent(Long id) {
        var student = studentRepository.findById(id);

        if (student == null) {
            return false;
        }

        student.isActive = false;

        return true;
    }

}
