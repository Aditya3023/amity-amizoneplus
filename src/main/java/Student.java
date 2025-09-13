import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private List<Course> enrolledCourses;

    public Student(String name, String email, String password) {
        super(name, email, password);
        this.enrolledCourses = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
}
