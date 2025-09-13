import java.util.ArrayList;
import java.util.List;

public class CourseManager {
    private List<Course> courses;

    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    // Add a course to the list
    public void addCourse(Course course) {
        courses.add(course);
        System.out.println(" Course added: " + course.getCourseName());
    }

    // Display all available courses
    public void displayAllCourses() {
        if (courses.isEmpty()) {
            System.out.println(" No courses available.");
            return;
        }

        System.out.println("\n Available Courses:");
        for (Course course : courses) {
            System.out.println("- " + course.getCourseInfo());
        }
    }

    // Get a course by name
    public Course getCourseByName(String courseName) {
        for (Course course : courses) {
            if (course.getCourseName().equalsIgnoreCase(courseName)) {
                return course;
            }
        }
        System.out.println(" Course '" + courseName + "' not found.");
        return null;
    }
}
