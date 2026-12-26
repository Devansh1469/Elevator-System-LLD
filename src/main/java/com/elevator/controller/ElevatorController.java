package main.java.com.elevator.controller;

import main.java.com.elevator.entity.ElevatorCar;
import main.java.com.elevator.enums.Direction;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.ArrayDeque;

public class ElevatorController implements Runnable {

    private PriorityQueue<Integer> upMinQ;
    private PriorityQueue<Integer> downMaxQ;

    private Queue<Integer> deferredrequests = new ArrayDeque<>();

    public ElevatorCar elevatorcar;

    private final Object monitor = new Object();

    ElevatorController(ElevatorCar elevatorcar) {
        this.elevatorcar = elevatorcar;
        upMinQ = new PriorityQueue<>();
        downMaxQ = new PriorityQueue<>(10, (a, b) -> Integer.compare(b, a));
    }

    public void submitrequest(int destfloor, int sourcefloor) {
        System.out.println("New request from " + sourcefloor + " to " + destfloor + " accepted.");

        if (sourcefloor == destfloor) {
            return;
        }

        Direction reqdirection;

        if (sourcefloor > destfloor)
            reqdirection = Direction.Down;
        else
            reqdirection = Direction.Up;

        synchronized (monitor) {

            if (elevatorcar.direction == Direction.Idle) {
                elevatorcar.direction = reqdirection;
            }

            if (reqdirection == elevatorcar.direction) {

                if (isAhead(sourcefloor, elevatorcar.direction)) {
                    addToHeap(sourcefloor, destfloor, reqdirection);
                } else {
                    if (!deferredrequests.contains(sourcefloor)) {
                        deferredrequests.offer(sourcefloor);
                    }
                    if (!deferredrequests.contains(destfloor)) {
                        deferredrequests.offer(destfloor);
                    }
                }
            } else {
                addToHeap(sourcefloor, destfloor, reqdirection);
            }

            monitor.notifyAll();
        }
    }

    private boolean isAhead(int sourcefloor, Direction direction) {

        if (direction == Direction.Up) {
            return sourcefloor >= elevatorcar.floor;
        }

        if (direction == Direction.Down) {
            return sourcefloor <= elevatorcar.floor;
        }

        return false;
    }

    private void addToHeap(int sourcefloor, int destfloor, Direction direction) {

        if (direction == Direction.Up) {
            if (!upMinQ.contains(sourcefloor))
                upMinQ.offer(sourcefloor);

            if (!upMinQ.contains(destfloor))
                upMinQ.offer(destfloor);

        } else {
            if (!downMaxQ.contains(sourcefloor))
                downMaxQ.offer(sourcefloor);

            if (!downMaxQ.contains(destfloor))
                downMaxQ.offer(destfloor);

        }
    }

    private void moveDeferredRequestsToHeap(Direction direction) {

        while (!deferredrequests.isEmpty()) {

            int floor = deferredrequests.poll();

            if (direction == Direction.Up) {
                if (!upMinQ.contains(floor))
                    upMinQ.offer(floor);

            } else {
                if (!downMaxQ.contains(floor))
                    downMaxQ.offer(floor);
            }
        }
    }

    @Override
    public void run() {
        ControlElevator();
    }

    public void ControlElevator() {
        while (!Thread.currentThread().isInterrupted()) {
            synchronized (monitor) {
                while (upMinQ.isEmpty() && downMaxQ.isEmpty() && deferredrequests.isEmpty()) {
                    try {
                        System.out.println("Elevator" + elevatorcar.id + " is Idle\n");
                        elevatorcar.direction = Direction.Idle;
                        monitor.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }

            Direction currentDirection = elevatorcar.direction;

            serveRequests(currentDirection);

            synchronized (monitor) {
                moveDeferredRequestsToHeap(currentDirection);

                elevatorcar.direction = currentDirection == Direction.Up
                        ? Direction.Down
                        : Direction.Up;
            }

            serveRequests(elevatorcar.direction); // Changed direction
        }
    }

    private void serveRequests(Direction direction) {

        PriorityQueue<Integer> currentQ = direction == Direction.Up ? upMinQ : downMaxQ;

        Integer firstFloor;

        synchronized (monitor) {

            firstFloor = currentQ.peek();

            if (firstFloor != null) {

                if (direction == Direction.Up && firstFloor < elevatorcar.floor) {

                    currentQ.poll();

                } else if (direction == Direction.Down && firstFloor > elevatorcar.floor) {

                    currentQ.poll();

                }
            }
        }

        if (firstFloor != null) {

            if (direction == Direction.Up && firstFloor < elevatorcar.floor) {

                System.out.println("Repositioning DOWN to floor: " + firstFloor);

                synchronized (monitor) {
                    elevatorcar.direction = Direction.Down;
                }

                elevatorcar.move(firstFloor, Direction.Down);

                synchronized (monitor) {
                    elevatorcar.direction = Direction.Up;
                }
            }

            else if (direction == Direction.Down && firstFloor > elevatorcar.floor) {

                System.out.println("Repositioning UP to floor: " + firstFloor);

                synchronized (monitor) {
                    elevatorcar.direction = Direction.Up;
                }

                elevatorcar.move(firstFloor, Direction.Up);

                synchronized (monitor) {
                    elevatorcar.direction = Direction.Down;
                }
            }
        }

        // Now serve the remaining floors in the requested direction.
        while (true) {
            Integer floor;

            synchronized (monitor) {
                floor = currentQ.poll();
            }

            if (floor == null) {
                break;
            }

            System.out.println("Moving to floor: " + floor);
            elevatorcar.move(floor, direction);
        }
    }
}