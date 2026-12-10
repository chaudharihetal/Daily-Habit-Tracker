package com.habittracker;
import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] habits = {"Study", "Exercise", "Reading"};
        boolean[] completed = new boolean[3];

        System.out.println("===== DAILY HABIT TRACKER =====");

        for (int i = 0; i < habits.length; i++) {
            System.out.println((i + 1) + ". " + habits[i]);
        }

        System.out.println("\nMark your completed habits:");

        for (int i = 0; i < habits.length; i++) {
            System.out.print(habits[i] + " (yes/no): ");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                completed[i] = true;
            }
        }

        System.out.println("\n===== DAILY REPORT =====");

        int count = 0;

        for (int i = 0; i < habits.length; i++) {
            System.out.println(habits[i] + ": " +
                (completed[i] ? "Completed" : "Not Completed"));

            if (completed[i]) {
                count++;
            }
        }

        System.out.println("\nTotal Completed: " + count + "/3");

        sc.close();
    }
}