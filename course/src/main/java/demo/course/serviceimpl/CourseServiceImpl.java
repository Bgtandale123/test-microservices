package demo.course.serviceimpl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo.course.model.Course;
import demo.course.repository.CourseRepository;
import demo.course.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(int id) {
        Optional<Course> optional = courseRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public Course updateCourse(int id, Course course) {
        Course existingCourse = getCourseById(id);
        if (existingCourse != null) {
            existingCourse.setCoursename(course.getCoursename());
            return courseRepository.save(existingCourse);
        }
        return null;
    }

    @Override
    public void deleteCourse(int id) {
        courseRepository.deleteById(id);
    }
}
