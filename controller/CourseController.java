package controller;

import dao.CourseDAO;
import java.util.List;
import model.Course;

public class CourseController {
    private final CourseDAO courseDao = new CourseDAO();

    public int addCourse(Course course) {
        
        if (course.getCode().isEmpty() || course.getCourseName().isEmpty()) {
            return -1; 
        }
        
        if (course.getSKS() <= 0) {
            return -3; 
        }
        
        List<Course> existing = courseDao.getCourses();
        for (Course c : existing) {
            if (c.getCode().equalsIgnoreCase(course.getCode())) {
                return -2; 
            }
        }
        return courseDao.insertCourse(course);
    }

    public List<Course> getCourses() {
        return courseDao.getCourses();
    }

    public int updateCourse(Course course) {
        
        if (course.getCode().isEmpty() || course.getCourseName().isEmpty()) {
            return -1; 
        }

        if (course.getSKS() <= 0) {
            return -3; 
        }
        return courseDao.updateCourse(course);
    }

    public int deleteCourse(int courseID) {

        if (courseID <= 0) {
            return -1; 
        }
        return courseDao.deleteCourse(courseID);
    }
}