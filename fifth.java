import java.util.concurrent.atomic.AtomicInteger;

class DroneHive {

    // Thread-safe counter
    private AtomicInteger totalDronesReturned = new AtomicInteger(0);

    // Visibility guarantee across all threads
    private volatile boolean emergencyAbort = false;

    // Drone lands and increments counter safely
    public void droneReturned() {
        int count = totalDronesReturned.incrementAndGet();

        System.out.println(
                Thread.currentThread().getName()
                        + " landed. Total Returned = "
                        + count
        );
    }

    // Radar detects storm
    public void triggerEmergencyAbort() {
        emergencyAbort = true;
        System.out.println("\n⚠ Emergency Abort Activated!");
    }

    // Check emergency status
    public boolean isEmergencyAbort() {
        return emergencyAbort;
    }

    public int getTotalDronesReturned() {
        return totalDronesReturned.get();
    }
}

public class fifth {

    public static void main(String[] args)
            throws InterruptedException {

        DroneHive hive = new DroneHive();

        Thread[] drones = new Thread[10];

        // Create drone threads
        for (int i = 0; i < drones.length; i++) {

            drones[i] = new Thread(() -> {

                try {
                    Thread.sleep((long) (Math.random() * 2000));

                    // Check for emergency
                    if (hive.isEmergencyAbort()) {
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " changing route due to storm!"
                        );
                        return;
                    }

                    hive.droneReturned();

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }, "Drone-" + (i + 1));

            drones[i].start();
        }

        // Simulate radar detecting storm
        Thread.sleep(1000);
        hive.triggerEmergencyAbort();

        // Wait for all drones
        for (Thread drone : drones) {
            drone.join();
        }

        System.out.println(
                "\nFinal Returned Drones = "
                        + hive.getTotalDronesReturned()
        );
    }
}