package se.ductus.enrollment.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import se.ductus.enrollment.entity.EnrollmentEntity;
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
    public List<EnrollmentEntity> getEnrollments() {
        return null;
    }
}
