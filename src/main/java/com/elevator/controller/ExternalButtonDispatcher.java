package main.java.com.elevator.controller;

public class ExternalButtonDispatcher {
    ElevatorScheduler elevatorscheduler;

    public ExternalButtonDispatcher(ElevatorScheduler elevatorscheduler){
        this.elevatorscheduler=elevatorscheduler;
    }

    public void submitrequest(int destfloor, int sourcefloor){
        ElevatorController controller= elevatorscheduler.assignelevator(destfloor,sourcefloor);
        controller.submitrequest(destfloor,sourcefloor);
    }
}
