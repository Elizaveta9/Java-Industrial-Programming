package com.example;

import java.util.ArrayList;
import java.util.Random;

public class ElevatorService {

    private static final int MIN_FLOOR = 1;
    private static final int MAX_FLOOR = 9;
    private static final int ELEVATOR_COUNT = 3;

    private final ArrayList<Elevator> elevators = new ArrayList<>();

    public ElevatorService() {
        Random random = new Random();
        for (int id = 1; id <= ELEVATOR_COUNT; id++) {
            int floor = id == 1 ? MIN_FLOOR : random.nextInt(MAX_FLOOR) + MIN_FLOOR;
            elevators.add(new Elevator(id, floor));
        }
    }

    public void showElevators() {
        for (Elevator elevator : elevators) {
            System.out.println("Лифт " + elevator.getID() + " находится на этаже " + elevator.getFloor());
        }
    }

    public void callElevator(int floor) {
        Elevator nearest = findNearest(floor);
        boolean leftFirstFloor = nearest.getFloor() == MIN_FLOOR && floor != MIN_FLOOR;

        nearest.goToFloor(floor);

        if (!isElevatorOnFirstFloor()) {
            Elevator returner = leftFirstFloor
                    ? findNearest(MIN_FLOOR, nearest)
                    : findNearest(MIN_FLOOR);
            returner.goToFloor(MIN_FLOOR);
        }
    }

    private Elevator findNearest(int floor) {
        return findNearest(floor, null);
    }

    private Elevator findNearest(int floor, Elevator excluded) {
        Elevator nearest = null;
        for (Elevator elevator : elevators) {
            if (elevator == excluded) {
                continue;
            }
            if (nearest == null
                    || Math.abs(elevator.getFloor() - floor) < Math.abs(nearest.getFloor() - floor)) {
                nearest = elevator;
            }
        }
        return nearest;
    }

    private boolean isElevatorOnFirstFloor() {
        for (Elevator elevator : elevators) {
            if (elevator.getFloor() == MIN_FLOOR) {
                return true;
            }
        }
        return false;
    }
}
