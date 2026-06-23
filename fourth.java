// Checked Exception
class HardwareLockException extends Exception {

    public HardwareLockException(String message) {
        super(message);
    }
}

// Unchecked Exception
class SensorCorruptionException extends RuntimeException {

    public SensorCorruptionException(String message) {
        super(message);
    }
}

// Resource Class
class TelemetryStream implements AutoCloseable {

    public TelemetryStream() {
        System.out.println("Telemetry Stream Opened");
    }

    public void readData(String data)
            throws HardwareLockException {

        if (data.equals("LOCKED")) {
            throw new HardwareLockException(
                    "Telemetry file is locked by OS."
            );
        }

        if (data.equals("CORRUPT")) {
            throw new SensorCorruptionException(
                    "Sensor reported impossible values."
            );
        }

        System.out.println("Telemetry Data Read Successfully: " + data);
    }

    @Override
    public void close() {
        System.out.println("Telemetry Stream Closed");
    }
}

public class fourth {

    public static void parseTelemetry(String data)
            throws HardwareLockException {

        // Try-With-Resources
        try (TelemetryStream stream = new TelemetryStream()) {

            stream.readData(data);

        } // close() called automatically
    }

    public static void main(String[] args) {

        // Case 1: Normal Data
        try {
            parseTelemetry("25C");
        }
        catch (HardwareLockException e) {
            System.out.println("Hardware Error: " + e.getMessage());
        }

        System.out.println();

        // Case 2: Recoverable Sensor Glitch
        try {
            parseTelemetry("CORRUPT");
        }
        catch (HardwareLockException e) {
            System.out.println("Hardware Error: " + e.getMessage());
        }
        catch (SensorCorruptionException e) {
            System.out.println("Sensor Warning Logged: "
                    + e.getMessage());
        }

        System.out.println();

        // Case 3: Fatal Hardware Failure
        try {
            parseTelemetry("LOCKED");
        }
        catch (HardwareLockException e) {
            System.out.println("Fatal Hardware Failure: "
                    + e.getMessage());
        }
    }
}