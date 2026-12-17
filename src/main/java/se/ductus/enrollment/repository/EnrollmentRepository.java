package se.ductus.enrollment.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.enrollment.entity.EnrollmentEntity;

@ApplicationScoped
public class EnrollmentRepository implements PanacheRepository<EnrollmentEntity> {
}
