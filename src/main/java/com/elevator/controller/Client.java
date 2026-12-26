package main.java.com.elevator.controller;

import java.util.Arrays;

import main.java.com.elevator.entity.Building;
import main.java.com.elevator.entity.ElevatorCar;
import main.java.com.elevator.strategies.*;

public class Client {
    public static void main(String[] args) {

        try {
            ElevatorCar car1 = new ElevatorCar(1, 1);
            ElevatorController controller1 = new ElevatorController(car1);

            ElevatorCar car2 = new ElevatorCar(2, 7);
            ElevatorController controller2 = new ElevatorController(car2);

            ElevatorScheduler elevatorscheduler = new ElevatorScheduler(Arrays.asList(controller1, controller2),new NearestStrategy());

            ExternalButtonDispatcher externaldispatcher = new ExternalButtonDispatcher(elevatorscheduler);

            ExternalButton externalbutton = new ExternalButton(externaldispatcher);

            Building building = new Building(10, externalbutton);

            new Thread(controller1, "Elevator-1").start();
            new Thread(controller2, "Elevator-2").start();

            //Uncomment the test you want to run

            // System.out.println("\n========== TEST 1: MULTIPLE UP REQUESTS ==========\n");

            building.onfloor(2).pressbutton(8);
            Thread.sleep(50);

            building.onfloor(3).pressbutton(9);
            Thread.sleep(50);

            building.onfloor(4).pressbutton(7);
            Thread.sleep(50);

            // ==========================================
            // TEST 2: Multiple DOWN requests
            // ==========================================

            // System.out.println("\n========== TEST 2: MULTIPLE DOWN REQUESTS
            // ==========\n");

            // building.onfloor(9).pressbutton(2);
            // Thread.sleep(50);

            // building.onfloor(8).pressbutton(3);
            // Thread.sleep(50);

            // building.onfloor(7).pressbutton(1);
            // Thread.sleep(50);

            // ==========================================
            // TEST 3: Opposite direction requests
            // ==========================================

            // System.out.println("\n========== TEST 3: OPPOSITE DIRECTIONS ==========\n");

            // building.onfloor(5).pressbutton(9);
            // Thread.sleep(50);

            // building.onfloor(6).pressbutton(2);
            // Thread.sleep(50);

            // building.onfloor(3).pressbutton(8);
            // Thread.sleep(50);

            // building.onfloor(8).pressbutton(4);
            // Thread.sleep(50);

            // ==========================================
            // TEST 4: Same source, different destinations
            // ==========================================

            // System.out.println("\n========== TEST 4: SAME SOURCE FLOOR ==========\n");

            // building.onfloor(5).pressbutton(9);
            // Thread.sleep(50);

            // building.onfloor(5).pressbutton(2);
            // Thread.sleep(50);

            // ==========================================
            // TEST 5: Same destination, different sources
            // ==========================================

            // System.out.println("\n========== TEST 5: SAME DESTINATION FLOOR
            // ==========\n");

            // building.onfloor(2).pressbutton(6);
            // Thread.sleep(50);

            // building.onfloor(8).pressbutton(6);
            // Thread.sleep(50);

            // ==========================================
            // TEST 6: Requests near building boundaries
            // ==========================================

            // System.out.println("\n========== TEST 6: BOUNDARY FLOORS ==========\n");

            // building.onfloor(1).pressbutton(10);
            // Thread.sleep(50);

            // building.onfloor(10).pressbutton(1);
            // Thread.sleep(50);

        } catch (Exception e) {
            System.out.println("Invalid request: " + e.getMessage()); //Should be handled differently. This would block further requests if this request is wrong.
        }

    }

}
