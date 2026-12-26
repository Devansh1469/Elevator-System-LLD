package main.java.com.elevator.entity;

import main.java.com.elevator.enums.Direction;
import main.java.com.elevator.enums.Status;

public class ElevatorCar {
    public int id;
    public volatile Direction direction;
    Status status;
    Display display;
    public volatile  int floor;

    public ElevatorCar(int id, int floor){
        this.id=id;
        this.floor=floor;
        this.status=Status.Idle;
        this.direction=Direction.Idle;
    }

    public void move(int floor, Direction direction){
        if(direction==Direction.Up){
            status=Status.Moving;
            while(this.floor!=floor){
                if(floor<this.floor)return;
                System.out.println("Elevator:"+ id +" Current floor: "+ this.floor);
                this.floor++;
            }
            System.out.println("Elevator:"+ id +" Opening Door. Floor: "+ this.floor+"\n");
        }
        else {
            status=Status.Moving;
            while(this.floor!=floor){
                if(floor>this.floor)return;
                System.out.println("Elevator:"+ id +" Current floor: "+ this.floor);
                this.floor--;
            }
            System.out.println("Elevator:"+ id + " Opening Door. Floor: "+ this.floor+"\n");
        }
        status=Status.Idle;
    }
}
