import java.util.*;

public class Scheduler {

    /**
     * First-Come, First-Served (FCFS)
     *
     * Jobs are taken in the order they are given and assigned
     * to machines in a simple round-robin fashion:
     *   Job 1 -> Machine 1
     *   Job 2 -> Machine 2
     *   Job 3 -> Machine 1
     *   Job 4 -> Machine 2
     *   ...
     *
     * This guarantees, for 5 jobs and 2 machines:
     *   Machine 1: jobs 1, 3, 5
     *   Machine 2: jobs 2, 4
     *
     * Time complexity: O(n)
     */
    public static List<Machine> scheduleFCFS(List<Job> jobs, int machineCount) {
        // Create machines
        List<Machine> machines = new ArrayList<>();
        for (int i = 0; i < machineCount; i++) {
            machines.add(new Machine(i + 1)); // IDs from 1..machineCount
        }

        int machineIndex = 0;
        for (Job job : jobs) {
            Machine machine = machines.get(machineIndex);
            machine.assignJob(job);

            // move to next machine in round-robin
            machineIndex = (machineIndex + 1) % machineCount;
        }

        return machines;
    }

    /**
     * Shortest Processing Time first (SPT).
     * Sort jobs by processing time ascending, then schedule using
     * a greedy "earliest free machine" rule.
     *
     * Time complexity: sort O(n log n) + assign O(n log m) → O(n log n)
     */
    public static List<Machine> scheduleSPT(List<Job> jobs, int machineCount) {
        List<Job> ordered = new ArrayList<>(jobs);
        ordered.sort(Comparator.comparingInt(Job::getProcessingTime));
        return scheduleWithOrder(ordered, machineCount);
    }

    /**
     * Earliest Due Date first (EDD).
     * Sort jobs by due date ascending, then schedule using
     * a greedy "earliest free machine" rule.
     *
     * Time complexity: O(n log n)
     */
    public static List<Machine> scheduleEDD(List<Job> jobs, int machineCount) {
        List<Job> ordered = new ArrayList<>(jobs);
        ordered.sort(Comparator.comparingInt(Job::getDueDate));
        return scheduleWithOrder(ordered, machineCount);
    }

    /**
     * Core greedy scheduler used by SPT and EDD:
     * Given an ordered list of jobs, assign each job to the machine
     * that is free the earliest (priority queue on nextFreeTime).
     *
     * - Building PQ: O(m)
     * - For each of n jobs: poll + offer = O(log m)
     * → Total: O(n log m)
     */
    private static List<Machine> scheduleWithOrder(List<Job> orderedJobs, int machineCount) {
        // Create machines
        List<Machine> machines = new ArrayList<>();
        for (int i = 0; i < machineCount; i++) {
            machines.add(new Machine(i + 1)); // IDs from 1..machineCount
        }

        // PriorityQueue of machines by earliest free time
        PriorityQueue<Machine> pq =
                new PriorityQueue<>(Comparator.comparingInt(Machine::getNextFreeTime));
        pq.addAll(machines);

        // Greedily assign each job
        for (Job job : orderedJobs) {
            Machine machine = pq.poll(); // machine free the earliest
            machine.assignJob(job);
            pq.offer(machine); // put back with updated nextFreeTime
        }

        return machines;
    }

    /**
     * Compute statistics and print a detailed per-job summary:
     * - which machine processed each job
     * - processing time, due date
     * - start time, end time
     * - status (LATE / ON TIME)
     * - slack (due - end; negative means late)
     *
     * Then prints overall metrics:
     * - makespan
     * - average completion time
     * - number of late jobs
     */
    public static void printScheduleStats(List<Machine> machines, List<Job> allJobs) {
        int makespan = 0;
        Map<Integer, Integer> jobCompletionTime = new HashMap<>();
        Map<Integer, Integer> jobMachine = new HashMap<>();

        // Build maps: job -> completion time, job -> machine
        for (Machine machine : machines) {
            for (ScheduledTask task : machine.getSchedule()) {
                int end = task.getEndTime();
                int jobId = task.getJob().getId();
                jobCompletionTime.put(jobId, end);
                jobMachine.put(jobId, machine.getId());
                if (end > makespan) {
                    makespan = end;
                }
            }
        }

        int sumCompletion = 0;
        int lateJobs = 0;

        System.out.println("\n=== Job Summary ===");
        System.out.println("Job | M | Proc | Due | Start | End |  Status  | Slack");
        System.out.println("----+---+------+-----+-------+-----+---------+------");

        for (Job job : allJobs) {
            int id = job.getId();
            int completion = jobCompletionTime.get(id);
            sumCompletion += completion;

            int due = job.getDueDate();
            String status = completion > due ? "LATE" : "ON TIME";
            int slack = due - completion; // negative means late

            if (completion > due) {
                lateJobs++;
            }

            // find the task to get its start time
            int start = -1;
            for (Machine machine : machines) {
                for (ScheduledTask task : machine.getSchedule()) {
                    if (task.getJob().getId() == id) {
                        start = task.getStartTime();
                        break;
                    }
                }
                if (start != -1) break;
            }

            System.out.printf(
                    "%3d | %1d | %4d | %3d | %5d | %3d | %8s | %4d%n",
                    id,
                    jobMachine.get(id),
                    job.getProcessingTime(),
                    due,
                    start,
                    completion,
                    status,
                    slack
            );
        }

        double avgCompletionTime = (double) sumCompletion / allJobs.size();

        System.out.println("\n=== Schedule Metrics ===");
        System.out.println("Makespan (total time to finish all jobs): " + makespan);
        System.out.println("Average Completion Time: " + String.format("%.2f", avgCompletionTime));
        System.out.println("Number of late jobs: " + lateJobs + "/" + allJobs.size());
    }
}
