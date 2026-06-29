package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Enrollment;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1001L, "Sinh vien X", 101L));
        enrollments.add(new Enrollment(1002L, "Sinh vien Y", 102L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }
}
