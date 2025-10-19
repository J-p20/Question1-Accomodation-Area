/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.accomodationarea;

/**
 *
 * @author lenovo
 */
import java.util.Scanner;
public class EstatesManager {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        AccomodationArea activeArea = gym; // Default area

        boolean running = true;
        while (running) {
            System.out.println("\n===== SPEKE APARTMENTS MENU =====");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON light (1–3)");
            System.out.println("Z – Switch OFF light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit");
            System.out.print("Enter your choice: ");
            String choice = input.nextLine().trim().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String areaChoice = input.nextLine().trim().toUpperCase();
                    if (areaChoice.equals("G")) {
                        activeArea = gym;
                        System.out.println("Active area set to Gym.");
                    } else if (areaChoice.equals("P")) {
                        activeArea = pool;
                        System.out.println("Active area set to Swimming.");
                    } else {
                        System.out.println("Invalid area. Try again.");
                    }
                    break;

                case "W":
                    int addCount = readPositiveInt(input, "Enter number of occupants to ADD: ");
                    activeArea.addOccupants(addCount);
                    System.out.println(addCount + " occupants added to " + activeArea.name);
                    break;

                case "X":
                    int removeCount = readPositiveInt(input, "Enter number of occupants to REMOVE: ");
                    activeArea.removeOccupants(removeCount);
                    System.out.println(removeCount + " occupants removed from " + activeArea.name);
                    break;

                case "Y":
                    int lightOn = readLightNumber(input, "Enter light number (1–3) to switch ON: ");
                    activeArea.switchOn(lightOn);
                    System.out.println("Light " + lightOn + " turned ON in " + activeArea.name);
                    break;

                case "Z":
                    int lightOff = readLightNumber(input, "Enter light number (1–3) to switch OFF: ");
                    activeArea.switchOff(lightOff);
                    System.out.println("Light " + lightOff + " turned OFF in " + activeArea.name);
                    break;

                case "R":
                    activeArea.report();
                    break;

                case "Q":
                    System.out.println("Exiting program... Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        input.close();
    }

    // --- Helper methods for validation ---
    private static int readPositiveInt(Scanner input, String prompt) {
        int n = -1;
        while (true) {
            System.out.print(prompt);
            try {
                n = Integer.parseInt(input.nextLine());
                if (n >= 0) break;
                System.out.println("Please enter a non-negative integer.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
        return n;
    }

    private static int readLightNumber(Scanner input, String prompt) {
        int n = -1;
        while (true) {
            System.out.print(prompt);
            try {
                n = Integer.parseInt(input.nextLine());
                if (n >= 1 && n <= 3) break;
                System.out.println("Light number must be between 1 and 3.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer (1–3).");
            }
        }
        return n;
    }
}

    

