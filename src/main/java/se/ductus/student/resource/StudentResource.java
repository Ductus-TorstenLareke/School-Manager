package se.ductus.student.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import se.ductus.student.dto.Student;
import se.ductus.student.service.StudentService;

import java.util.List;

@Path("/students")
public class StudentResource {

    private final StudentService studentService;

    @Inject
    public StudentResource(StudentService studentService) {
        this.studentService = studentService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Student> students() {
        return studentService.getStudents();
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public boolean deactivate(@PathParam("id") Long id) {
        return studentService.deactivateStudent(id);
    }
}
