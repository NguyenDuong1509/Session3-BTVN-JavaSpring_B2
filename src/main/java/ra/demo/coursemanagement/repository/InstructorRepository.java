package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>();
    private long idCounter = 3;

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "nva@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "ttb@example.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(Long id) {
        return instructors.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Instructor create(Instructor instructor) {
        instructor.setId(idCounter++);
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor updatedInstructor) {
        Instructor existing = findById(id);
        if (existing != null) {
            existing.setName(updatedInstructor.getName());
            existing.setEmail(updatedInstructor.getEmail());
            return existing;
        }
        return null;
    }

    public void deleteById(Long id) {
        instructors.removeIf(i -> i.getId().equals(id));
    }
}
