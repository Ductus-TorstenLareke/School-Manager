package se.ductus.course.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class  CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;

    @Column(name = "is_required")
    public boolean isRequired;
}
