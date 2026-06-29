package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Course;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(101L, "Lập trình Java", "Active", 1L));
        courses.add(new Course(102L, "Cơ sở dữ liệu", "Active", 2L));
    }

    public List<Course> findAll() {
        return courses;
    }
}
