
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Goal {

    String task;
    LocalTime time;

    Goal(String task, LocalTime time) {
        this.task = task;
        this.time = time;
    }
}

public class GoalReminder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Goal> goals = new ArrayList<>();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.println("---- Daily Goal Reminder ----");

        while (true) {
            try {
                System.out.print("Enter your goal/task (or type 'done' to finish): ");
                String task = scanner.nextLine();
                if (task.equalsIgnoreCase("done")) {
                    break;
                }

                if (task.trim().isEmpty()) {
                    System.out.println("Task cannot be empty. Try again.");
                    continue;
                }

                System.out.print("Enter time for \"" + task + "\" in 24-hour format (HH:mm): ");
                String timeInput = scanner.nextLine();
                LocalTime time = LocalTime.parse(timeInput, timeFormatter);

                goals.add(new Goal(task, time));
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
            }
        }

        Timer timer = new Timer();

        for (Goal goal : goals) {
            long delay = Duration.between(LocalTime.now(), goal.time).toMillis();
            if (delay < 0) {
                System.out.println("Time for task \"" + goal.task + "\" has already passed. Skipping...");
                continue;
            }

            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    System.out.println("🔔 Reminder: " + goal.task + " at " + goal.time);
                }
            }, delay);
        }

        System.out.println("All reminders have been scheduled. App will keep running...");
    }
}
