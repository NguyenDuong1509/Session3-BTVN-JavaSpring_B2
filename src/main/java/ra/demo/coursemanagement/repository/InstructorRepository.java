package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "nva@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "ttb@example.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }
}
