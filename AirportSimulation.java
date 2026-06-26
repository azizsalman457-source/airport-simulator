import java.util.LinkedList;
import java.util.Random;

class LandingPlane {
    String planeID;
    int fuelLevel;

    public LandingPlane(String planeID, int fuelLevel) {
        this.planeID = planeID;
        this.fuelLevel = fuelLevel;
    }

    public String toString() {
        return planeID + " (Fuel: " + fuelLevel + ")";
    }
}

class LandingQueue {
    private LinkedList<LandingPlane> queue = new LinkedList<>();

    public void addPlane(LandingPlane plane) {
        if (queue.isEmpty()) {
            queue.add(plane);
        } else {
            int i = 0;
            for (; i < queue.size(); i++) {
                if (plane.fuelLevel < queue.get(i).fuelLevel) {
                    break;
                }
            }
            queue.add(i, plane);
        }
        System.out.println("Plane added for landing: " + plane);
    }

    public LandingPlane removePlane() {
        if (queue.isEmpty()) {
            System.out.println("No planes waiting to land.");
            return null;
        }
        LandingPlane plane = queue.removeFirst();
        System.out.println("Plane has landed: " + plane);
        return plane;
    }

    public void displayQueue() {
        System.out.println("Current landing queue:");
        for (LandingPlane plane : queue) {
            System.out.println(plane);
        }
    }
}

class TakeoffPlane {
    String planeID;
    int arrivalTime;

    public TakeoffPlane(String planeID, int arrivalTime) {
        this.planeID = planeID;
        this.arrivalTime = arrivalTime;
    }

    public String toString() {
        return planeID + " (Arrival order: " + arrivalTime + ")";
    }
}

class TakeoffQueue {
    private LinkedList<TakeoffPlane> queue = new LinkedList<>();

    public void addPlane(TakeoffPlane plane) {
        queue.addLast(plane);
        System.out.println("Plane added for takeoff: " + plane);
    }

    public TakeoffPlane removePlane() {
        if (queue.isEmpty()) {
            System.out.println("No planes waiting for takeoff.");
            return null;
        }
        TakeoffPlane plane = queue.removeFirst();
        System.out.println("Plane has taken off: " + plane);
        return plane;
    }

    public void displayQueue() {
        System.out.println("Current takeoff queue:");
        for (TakeoffPlane plane : queue) {
            System.out.println(plane);
        }
    }
}

public class AirportSimulation {
    public static void main(String[] args) {
        LandingQueue landingQueue = new LandingQueue();
        TakeoffQueue takeoffQueue = new TakeoffQueue();
        Random rand = new Random();

        for (int i = 1; i <= 5; i++) {
            landingQueue.addPlane(new LandingPlane("L" + i, rand.nextInt(100) + 1));
        }

        for (int i = 1; i <= 5; i++) {
            takeoffQueue.addPlane(new TakeoffPlane("T" + i, i));
        }

        System.out.println("\n--- Initial State ---");
        landingQueue.displayQueue();
        takeoffQueue.displayQueue();

        System.out.println("\n--- Processing Events ---");
        landingQueue.removePlane();
        takeoffQueue.removePlane();

        System.out.println("\n--- State After Processing ---");
        landingQueue.displayQueue();
        takeoffQueue.displayQueue();
    }
}