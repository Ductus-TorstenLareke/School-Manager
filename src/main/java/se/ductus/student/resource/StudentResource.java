package se.ductus.student.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import se.ductus.student.dto.Student;

@Path("/students")
public class StudentResource {

    // Mocked array of students
    public Student[] students = {
            new Student(1, "Olof Viktor", true),
            new Student(2, "Elisa Pettersson", true),
            new Student(3, "Emil Svensson", true),
            new Student(4, "Ana Fernandez", false)
    };

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Student[] students() {
        return students;
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Student specificStudent(@PathParam("id") int id) {
        if (id < 0 || id >= students.length) {
            throw new NotFoundException();
        }

        return students[id];
    }
}
