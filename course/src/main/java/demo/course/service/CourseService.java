package demo.course.service;

import java.util.List;
import demo.course.model.Course;

public interface CourseService {
    Course saveCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(int id);
    Course updateCourse(int id, Course course);
    void deleteCourse(int id);
}
