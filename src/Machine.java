import java.util.ArrayList;
import java.util.List;

public class Machine {
    private int id;
    private int nextFreeTime;
    private List<ScheduledTask> schedule;

    public Machine(int id) {
        this.id = id;
        this.nextFreeTime = 0;
        this.schedule = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getNextFreeTime() {
        return nextFreeTime;
    }

    public List<ScheduledTask> getSchedule() {
        return schedule;
    }

    public void assignJob(Job job) {
        int start = nextFreeTime;
        int end = start + job.getProcessingTime();
        ScheduledTask task = new ScheduledTask(job, start, end);
        schedule.add(task);
        nextFreeTime = end;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Machine " + id + ":\n");
        for (ScheduledTask task : schedule) {
            sb.append("  ").append(task).append("\n");
        }
        return sb.toString();
    }
}
