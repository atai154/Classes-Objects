import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public class CampusLifeApp {

        public static void main(String[] args) {

            // ===== 1. Create Courses =====
            course oop = new course("OOP", "Dr. Lee", 6);
            course math = new course("Discrete Math", "Dr. Smith", 5);
            course english = new course("English", "Ms. Brown", 3);

            ArrayList<course> courses = new ArrayList<>();
            courses.add(oop);
            courses.add(math);
            courses.add(english);

            // ===== 2. Create Assignment Tasks =====
            Assignment t1 = new Assignment("Lab 1", oop, 4, 1);
            Assignment t2 = new Assignment("Project", oop, 10, 7);
            Assignment t3 = new Assignment("Homework 3", math, 3, 2);
            Assignment t4 = new Assignment("Essay", english, 5, 5);
            Assignment t5 = new Assignment("Quiz Prep", math, 2, 0);

            ArrayList<Assignment> tasks = new ArrayList<>();
            tasks.add(t1);
            tasks.add(t2);
            tasks.add(t3);
            tasks.add(t4);
            tasks.add(t5);

            // ===== 3. Create Study Sessions =====
            StudySession s1 = new StudySession(oop, 120);
            StudySession s2 = new StudySession(math, 90);
            StudySession s3 = new StudySession(oop, 60);
            StudySession s4 = new StudySession(english, 45);

            ArrayList<StudySession> sessions = new ArrayList<>();
            sessions.add(s1);
            sessions.add(s2);
            sessions.add(s3);
            sessions.add(s4);

            // ===== PRINT COURSES =====
            System.out.println("===== COURSES =====");
            for (course c : courses) {
                System.out.println(c);
            }

            // ===== PRINT ASSIGNMENTS =====
            System.out.println("\n===== ASSIGNMENTS =====");
            for (Assignment task : tasks) {
                if (task.isUrgent()) {
                    System.out.println(task + "  <<< URGENT!");
                } else {
                    System.out.println(task);
                }
            }

            // ===== TOTAL REMAINING HOURS =====
            int totalHours = 0;
            for (Assignment task : tasks) {
                if (!task.isCompleted()) {
                    totalHours += task.getEstimatedHours();
                }
            }
            System.out.println("\nTotal estimated hours remaining: " + totalHours);

            // ===== TOTAL STUDY TIME PER COURSE =====
            System.out.println("\n===== STUDY TIME PER COURSE =====");
            for (course c : courses) {
                double totalStudyHours = 0;
                for (StudySession session : sessions) {
                    if (session.getCourse() == c) {
                        totalStudyHours += session.hours();
                    }
                }
                System.out.println(c.getName() + ": " + totalStudyHours + " hours");
            }

            // ===== MARK ONE TASK COMPLETED =====
            System.out.println("\n===== MARKING 'Lab 1' AS COMPLETED =====");
            t1.markCompleted();
            System.out.println(t1);

            // Recalculate remaining hours
            totalHours = 0;
            for (Assignment task : tasks) {
                if (!task.isCompleted()) {
                    totalHours += task.getEstimatedHours();
                }
            }
            System.out.println("New total estimated hours remaining: " + totalHours);
        }
    }
}