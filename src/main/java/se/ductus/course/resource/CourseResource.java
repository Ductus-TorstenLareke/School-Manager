package se.ductus.course.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import se.ductus.course.dto.Course;

@Path("/courses")
public class CourseResource {

    // Mocked array of courses
    public Course[] courses = {
            new Course(1, "Math 1A", 30, true),
            new Course(2, "History 1", 15, false),
            new Course(3, "English 2", 30, true),
            new Course(4, "Physics 1", 15, false),
            new Course(5, "Math 2A", 30, true)
    };

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Course[] courses() {
        return courses;
    }
}

