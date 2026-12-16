package se.ductus.student.service;

import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.student.dto.Student;

import java.util.Arrays;
import java.util.List;

@ApplicationScoped
public class StudentService {

    // Mocked array of students
    public Student[] students = {
            new Student(1, "Olof Viktor", true),
            new Student(2, "Elisa Pettersson", true),
            new Student(3, "Emil Svensson", true),
            new Student(4, "Ana Fernandez", false)
    };

    public List<Student> getStudents() {
        return Arrays.asList(students);
    }

}
