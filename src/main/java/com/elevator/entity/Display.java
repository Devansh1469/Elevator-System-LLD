package main.java.com.elevator.entity;

import main.java.com.elevator.enums.Direction;

public class Display {
    Floors floor;
    Direction direction;

    public Display(Floors floor,Direction direction){
        this.floor=floor;
        this.direction=direction;
    }

    public int GetFloor(){
        return floor.curfloor;
    }

    public Direction GetDirection(){
        return direction;
    }
}
