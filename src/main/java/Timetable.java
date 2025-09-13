import java.util.HashMap;
import java.util.Map;

public class Timetable {
    private Map<String, String> schedule;

    public Timetable() {
        this.schedule = new HashMap<>();
    }

    public void addSchedule(String courseCode, String timing) {
        schedule.put(courseCode, timing);
    }

    public void viewSchedule() {
        System.out.println("\n Full Timetable:");
        for (Map.Entry<String, String> entry : schedule.entrySet()) {
            System.out.println("- " + entry.getKey() + " : " + entry.getValue());
        }
    }
}
