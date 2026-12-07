package com.example;

public class Elevator {

    private int floor;
    private final int ID;

    public Elevator(int ID, int floor) {
        this.ID = ID;
        this.floor = floor;
    }

    public void goToFloor(int floor) {
        this.floor = floor;
        System.out.println("На этаж " + floor + " приехал лифт " + ID);
    }

    public int getFloor() {
        return floor;
    }

    public int getID() {
        return ID;
    }
}
