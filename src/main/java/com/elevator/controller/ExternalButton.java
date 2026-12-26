package main.java.com.elevator.controller;

public class ExternalButton {
    ExternalButtonDispatcher externalButtonDispatcher;

    public ExternalButton(ExternalButtonDispatcher externalButtonDispatcher){
        this.externalButtonDispatcher=externalButtonDispatcher;
    }

    public void pressbutton(int destfloor, int sourcefloor){
        externalButtonDispatcher.submitrequest(destfloor, sourcefloor);
    }
}
