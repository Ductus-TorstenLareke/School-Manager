package se.ductus.student.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import se.ductus.student.dto.Student;

@Path("/students")
public class StudentResource {

    // Mocked list of students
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
    public Student specificStudent(int id){
        return students[id];
    }
}
