package se.ductus.student.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import org.eclipse.microprofile.openapi.annotations.Operation;
import se.ductus.student.dto.*;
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
    @Operation(summary = "Get a list of all students.")
    public List<Student> students() {
        return studentService.getStudents();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Get a student by ID.")
    public Student student(Long id) {
        return studentService.getStudent(id);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Create a new student.")
    public Student createStudent(StudentCreateRequest request) {
        return studentService.createStudent(request);
    }

    @POST
    @Path("/search")
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Search for a collection of students using optional filters.")
    public List<Student> searchStudents(StudentSearchRequest request) {
        return studentService.searchStudents(request);
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Update an existing student.")
    public Student updateStudent(StudentUpdateRequest request) {
        return studentService.updateStudent(request);
    }
}
