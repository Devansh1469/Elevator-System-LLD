package main.java.com.elevator.entity;

import main.java.com.elevator.controller.ExternalButton;

public class Floors {
    int curfloor;
    ExternalButton externalbutton;

    public Floors(int id, ExternalButton externalbutton){
        this.curfloor=id;
        this.externalbutton=externalbutton;
    }

    public void pressbutton(int destfloor){
        externalbutton.pressbutton(destfloor,curfloor);
    }
}
