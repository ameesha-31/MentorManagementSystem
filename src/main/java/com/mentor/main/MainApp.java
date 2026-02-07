package com.mentor.main;

import java.util.List;
import java.util.Scanner;

import com.mentor.dao.MentorDAO;
import com.mentor.entity.Mentor;

public class MainApp {

    public static void main(String[] args) {

        MentorDAO dao = new MentorDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Mentor Management System =====");
            System.out.println("1. Add Mentor");
            System.out.println("2. View Mentor by ID");
            System.out.println("3. View All Mentors");
            System.out.println("4. Update Mentor");
            System.out.println("5. Delete Mentor");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    dao.saveMentor(new Mentor(id, name, email));
                    break;

                case 2:
                    System.out.print("Enter Mentor ID: ");
                    int searchId = sc.nextInt();

                    Mentor mentor = dao.getMentorById(searchId);
                    if (mentor != null) {
                        System.out.println(mentor.getId() + " | " +
                                           mentor.getName() + " | " +
                                           mentor.getEmail());
                    } else {
                        System.out.println("Mentor not found");
                    }
                    break;

                case 3:
                    List<Mentor> mentors = dao.getAllMentors();
                    for (Mentor m : mentors) {
                        System.out.println(m.getId() + " | " +
                                           m.getName() + " | " +
                                           m.getEmail());
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int upId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new email: ");
                    String newEmail = sc.nextLine();

                    dao.updateMentor(new Mentor(upId, newName, newEmail));
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    dao.deleteMentor(delId);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
