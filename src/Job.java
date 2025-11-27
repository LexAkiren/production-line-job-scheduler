public class Job {
    private int id;
    private int processingTime;
    private int dueDate; // used for EDD and lateness

    public Job(int id, int processingTime, int dueDate) {
        this.id = id;
        this.processingTime = processingTime;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public int getProcessingTime() {
        return processingTime;
    }

    public int getDueDate() {
        return dueDate;
    }

    @Override
    public String toString() {
        return "Job{id=" + id +
               ", p=" + processingTime +
               ", d=" + dueDate + "}";
    }
}
