public class ScheduledTask {
    private Job job;
    private int startTime;
    private int endTime;

    public ScheduledTask(Job job, int startTime, int endTime) {
        this.job = job;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Job getJob() {
        return job;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public boolean isLate() {
        return endTime > job.getDueDate();
    }

    @Override
    public String toString() {
        String status = isLate() ? "LATE" : "ON TIME";
        return "Job " + job.getId() +
               " [start=" + startTime +
               ", end=" + endTime +
               ", due=" + job.getDueDate() +
               "] (" + status + ")";
    }
}
