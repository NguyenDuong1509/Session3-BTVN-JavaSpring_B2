package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Course;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();
    private long idCounter = 103;

    public CourseRepository() {
        courses.add(new Course(101L, "Lập trình Java", "Active", 1L));
        courses.add(new Course(102L, "Cơ sở dữ liệu", "Active", 2L));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Course create(Course course) {
        course.setId(idCounter++);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course updatedCourse) {
        Course existing = findById(id);
        if (existing != null) {
            existing.setTitle(updatedCourse.getTitle());
            existing.setStatus(updatedCourse.getStatus());
            existing.setInstructorId(updatedCourse.getInstructorId());
            return existing;
        }
        return null;
    }

    public void deleteById(Long id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
}
