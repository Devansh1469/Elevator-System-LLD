package main.java.com.elevator.strategies;

import main.java.com.elevator.controller.ElevatorController;
import main.java.com.elevator.enums.Direction;

import java.util.List;

public class NearestStrategy implements ElevatorSelectionStrategy{

    @Override
    public ElevatorController selectelevator(List<ElevatorController> controllers, int destfloor, int sourcefloor){
        if (sourcefloor == destfloor) {
            return null;
        }
        Direction reqdirection = sourcefloor > destfloor ? Direction.Down : Direction.Up;

        ElevatorController bestMoving=null;
        ElevatorController bestIdle=null;
        ElevatorController bestAny=null;

        int minMovingDist=Integer.MAX_VALUE;
        int minIdleDist=Integer.MAX_VALUE;
        int minAnyDist=Integer.MAX_VALUE;

        for(ElevatorController controller : controllers){
            int curfloor = controller.elevatorcar.floor;
            Direction elevatordirection=controller.elevatorcar.direction;
            int dist=Math.abs(curfloor - sourcefloor);

            if (dist < minAnyDist) {
                minAnyDist = dist;
                bestAny = controller;
            }
            if (elevatordirection == Direction.Idle){
                if (dist < minIdleDist){
                    minIdleDist = dist;
                    bestIdle = controller;
                }
            }
            else if (elevatordirection == reqdirection){
                boolean near = (reqdirection == Direction.Up && curfloor <= sourcefloor) || (reqdirection == Direction.Down && curfloor >= sourcefloor);

                if (near && dist < minMovingDist) {
                    minMovingDist = dist;
                    bestMoving = controller;
                }
            }
        }

        ElevatorController selected;

        if (bestMoving != null){
            selected = bestMoving;
        } 
        else if (bestIdle != null){
            selected = bestIdle;
        } 
        else{
            selected = bestAny;
        }

        if (selected != null){
            System.out.println("Selected Elevator: " + selected.elevatorcar.id + " for request: " + sourcefloor + " -> " + destfloor);
        }
        return selected;
    }
}