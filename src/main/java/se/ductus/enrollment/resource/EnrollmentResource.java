package se.ductus.enrollment.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import se.ductus.enrollment.dto.Enrollment;
import se.ductus.enrollment.service.EnrollmentService;

import java.util.List;

@Path("/enrollments")
public class EnrollmentResource {

    private final EnrollmentService enrollmentService;

    @Inject
    public EnrollmentResource(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Enrollment> getEnrollments() {
        return enrollmentService.getEnrollments();
    }

    @GET
    @Path("/{studentId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Enrollment> getEnrollments(@PathParam("studentId") Long studentId) {
        return enrollmentService.getStudentEnrollments(studentId);
    }
}
