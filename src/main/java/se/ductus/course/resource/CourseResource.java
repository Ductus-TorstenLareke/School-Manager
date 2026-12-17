package se.ductus.course.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import se.ductus.course.dto.Course;
import se.ductus.course.service.CourseService;

import java.util.List;

@Path("/courses")
public class CourseResource {

    private final CourseService courseService;

    @Inject
    public CourseResource(CourseService courseService) {
        this.courseService = courseService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Get a list of all courses.")
    public List<Course> courses() {
        return courseService.getCourses();
    }
}

