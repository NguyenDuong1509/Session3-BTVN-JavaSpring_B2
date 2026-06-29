package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Enrollment;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private long idCounter = 1003;

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1001L, "Sinh vien X", 101L));
        enrollments.add(new Enrollment(1002L, "Sinh vien Y", 102L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Enrollment findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Enrollment create(Enrollment enrollment) {
        enrollment.setId(idCounter++);
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment updatedEnrollment) {
        Enrollment existing = findById(id);
        if (existing != null) {
            existing.setStudentName(updatedEnrollment.getStudentName());
            existing.setCourseId(updatedEnrollment.getCourseId());
            return existing;
        }
        return null;
    }

    public void deleteById(Long id) {
        enrollments.removeIf(e -> e.getId().equals(id));
    }
}
