package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        VehicleSystem vs = new VehicleSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Vehicle\n2.View Available Vehicles\n3.Rent Vehicle\n4.Return Vehicle\n5.View Rented Vehicles\n6.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: vs.addVehicle(); break;
                case 2: vs.viewAvailable(); break;
                case 3: vs.rentVehicle(); break;
                case 4: vs.returnVehicle(); break;
                case 5: vs.viewRented(); break;
                case 6:
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}