import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();

        System.out.print("Enter number of machines: ");
        int m = sc.nextInt();

        List<Job> jobs = new ArrayList<>();
        System.out.println("Enter jobs as: processingTime dueDate");
        for (int i = 1; i <= n; i++) {
            System.out.print("Job " + i + ": ");
            int p = sc.nextInt();
            int d = sc.nextInt();
            jobs.add(new Job(i, p, d)); // auto ID
        }

        // FCFS
        System.out.println("\n===== FCFS Schedule =====");
        List<Machine> fcfsMachines = Scheduler.scheduleFCFS(jobs, m);
        for (Machine machine : fcfsMachines) {
            System.out.println(machine);
        }
        Scheduler.printScheduleStats(fcfsMachines, jobs);

        // SPT
        System.out.println("\n===== SPT Schedule =====");
        List<Machine> sptMachines = Scheduler.scheduleSPT(jobs, m);
        for (Machine machine : sptMachines) {
            System.out.println(machine);
        }
        Scheduler.printScheduleStats(sptMachines, jobs);

        // EDD
        System.out.println("\n===== EDD Schedule =====");
        List<Machine> eddMachines = Scheduler.scheduleEDD(jobs, m);
        for (Machine machine : eddMachines) {
            System.out.println(machine);
        }
        Scheduler.printScheduleStats(eddMachines, jobs);

        sc.close();
    }
}
