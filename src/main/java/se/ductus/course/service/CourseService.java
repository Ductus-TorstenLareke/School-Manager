package se.ductus.course.service;

import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.course.dto.Course;
import se.ductus.course.repository.CourseRepository;

import java.util.List;

@ApplicationScoped
public class CourseService {

    private final CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses() {
        return courseRepository.listAll()
                .stream()
                .map(entity -> new Course(
                        entity.id,
                        entity.name,
                        entity.isRequired
                ))
                .toList();
    }
}
