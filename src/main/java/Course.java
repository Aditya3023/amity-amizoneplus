import java.util.HashMap;
import java.util.Map;

public class Course {
    private String courseName;
    private Faculty faculty;
    private Map<Student, Double> studentGrades;

    public Course(String courseName, Faculty faculty) {
        this.courseName = courseName;
        this.faculty = faculty;
        this.studentGrades = new HashMap<>();
    }

    public String getCourseName() {
        return courseName;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public String getCourseInfo() {
        return courseName + " (Instructor: " + faculty.getName() + ")";
    }

    // ✅ **Fix: Add assignGrade method**
    public void assignGrade(Student student, double grade) {
        studentGrades.put(student, grade);
        System.out.println(" Grade assigned: " + student.getName() + " got " + grade + " in " + courseName);
    }
}
