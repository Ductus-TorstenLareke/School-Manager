package se.ductus.student.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.student.entity.StudentEntity;

@ApplicationScoped
public class StudentRepository implements PanacheRepository<StudentEntity> {

}
