package main.java.com.elevator.entity;

import java.util.ArrayList;
import main.java.com.elevator.controller.ExternalButton;
import java.util.List;

public class Building {
    List<Floors> floors=new ArrayList<>();

    public Building(int floor, ExternalButton externalbutton){
        for(int i=1;i<=floor;i++){
            floors.add(new Floors(i,externalbutton));
        }
    }

    public Floors onfloor(int floor){
        return floors.get(floor-1);
    }
}
