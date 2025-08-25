package demo.course.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import demo.course.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
}
