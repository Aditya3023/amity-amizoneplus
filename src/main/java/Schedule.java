public class Schedule {
    private String courseId;
    private String day;
    private String time;

    public Schedule(String courseId, String day, String time) {
        this.courseId = courseId;
        this.day = day;
        this.time = time;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getDay() {
        return day;
    }

    public String getTime() {
        return time;
    }
}
