package se.ductus.student.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.student.dto.StudentSearchRequest;
import se.ductus.student.entity.StudentEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class StudentRepository implements PanacheRepository<StudentEntity> {

    public List<StudentEntity> search (StudentSearchRequest request) {
        List<String> filters = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();

        if (request.name() != null) {
            filters.add("lower(name) like :name");
            params.put("name", "%" + request.name().toLowerCase() + "%");
        }

        if (request.isActive() != null) {
            filters.add("isActive = :isActive");
            params.put("isActive", request.isActive());
        }

        Sort sort = switch (request.sortBy()) {
            case NAME -> Sort.by("name").descending();
            case ID -> Sort.by("id").descending();
        };

        System.out.println("Request: " + request);
        System.out.println("Filters: " + filters);
        System.out.println("Params: " + params);

        if (filters.isEmpty()) {
            return listAll(sort);
        }

        return list(String.join(" and ", filters), sort, params);
    }
}
