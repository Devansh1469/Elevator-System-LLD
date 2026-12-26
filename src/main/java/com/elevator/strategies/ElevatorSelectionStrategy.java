package main.java.com.elevator.strategies;

import main.java.com.elevator.controller.ElevatorController;

import java.util.List;

public interface ElevatorSelectionStrategy {
    ElevatorController selectelevator(List<ElevatorController> elevatorcontrollers, int destfloor, int sourcefloor);
}
