package se.ductus.course.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.course.entity.CourseEntity;

@ApplicationScoped
public class CourseRepository implements PanacheRepository<CourseEntity> {
}
