public class Faculty extends User {
    public Faculty(String name, String email, String password) {
        super(name, email, password);
    }

    // Faculty assigns a grade to a student for a specific course
    public void assignGrade(Course course, Student student, double grade) {
        course.assignGrade(student, grade); // ✅ This should now work
    }
}
        