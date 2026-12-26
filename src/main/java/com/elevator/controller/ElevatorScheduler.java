package main.java.com.elevator.controller;

import main.java.com.elevator.strategies.ElevatorSelectionStrategy;

import java.util.List;

public class ElevatorScheduler {
    private final List<ElevatorController> elevatorcontroller;
    private ElevatorSelectionStrategy strategy;

    public ElevatorScheduler(List<ElevatorController> elevatorcontroller, ElevatorSelectionStrategy strategy){
        this.elevatorcontroller=elevatorcontroller;
        this.strategy=strategy;
    }

    public void setstrategy(ElevatorSelectionStrategy strategy){
        this.strategy=strategy;
    }

    public ElevatorController assignelevator(int destfloor, int sourcefloor){
        return strategy.selectelevator(elevatorcontroller, destfloor, sourcefloor);
    }
}
