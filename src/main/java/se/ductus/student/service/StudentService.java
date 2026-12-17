package se.ductus.student.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import se.ductus.student.dto.*;
import se.ductus.student.entity.StudentEntity;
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

    public Student getStudent(Long id) {
       var entity = studentRepository.findById(id);

       return new Student(entity.id, entity.name, entity.isActive);
    }

    public List<Student> searchStudents(StudentSearchRequest request) {
        return studentRepository.search(request)
                .stream()
                .map(entity -> new Student(
                        entity.id,
                        entity.name,
                        entity.isActive
                ))
                .toList();
    }

    @Transactional
    public Student createStudent(StudentCreateRequest request) {
        var entity = new StudentEntity();

        entity.name = request.name();
        entity.isActive = request.isActive();

        studentRepository.persist(entity);

        return new Student(entity.id, entity.name, entity.isActive);
    }

    @Transactional
    public Student updateStudent(StudentUpdateRequest request) {
        var entity = studentRepository.findById(request.id());

        if (entity == null) {
            throw new NotFoundException("Student not found");
        }

        entity.name = request.name();
        entity.isActive = request.isActive();

        return new Student(entity.id, entity.name, entity.isActive);
    }
}
