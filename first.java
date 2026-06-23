abstract class SpaceVessel {
    // Data types chosen for minimum memory usage

    protected short shipID;          // Max 30,000
    protected boolean operational;   // True/False
    protected char fleetClass;       // A, B, C

    public SpaceVessel(short shipID, boolean operational, char fleetClass) {
        this.shipID = shipID;
        this.operational = operational;
        this.fleetClass = fleetClass;
    }
}

class MiningShip extends SpaceVessel {

    // 2D Array: Bays × Containers
    private float[][] oreWeights;

    public MiningShip(short shipID, boolean operational,
                      char fleetClass, float[][] oreWeights) {
        super(shipID, operational, fleetClass);
        this.oreWeights = oreWeights;
    }

    // Calculate total ore weight on the ship
    public float calculateTotalOreWeight() {
        float total = 0.0f;

        for (int i = 0; i < oreWeights.length; i++) {
            for (int j = 0; j < oreWeights[i].length; j++) {
                total += oreWeights[i][j];
            }
        }

        return total;
    }

    // Find the heaviest container
    public float findHeaviestContainer() {
        float maxWeight = oreWeights[0][0];

        for (int i = 0; i < oreWeights.length; i++) {
            for (int j = 0; j < oreWeights[i].length; j++) {
                if (oreWeights[i][j] > maxWeight) {
                    maxWeight = oreWeights[i][j];
                }
            }
        }

        return maxWeight;
    }
}

public class first {
    public static void main(String[] args) {

        // Cargo hold (Bays × Containers)
        float[][] cargo1 = {
                {1200.5f, 2500.75f, 1800.25f},
                {3000.0f, 4500.5f, 2200.0f},
                {1700.0f, 5200.25f, 4100.0f}
        };

        float[][] cargo2 = {
                {1000.0f, 2000.0f},
                {3500.5f, 4000.0f}
        };

        // Fleet maintained as 1D array of SpaceVessel objects
        SpaceVessel[] fleet = new SpaceVessel[2];

        fleet[0] = new MiningShip((short)1001, true, 'A', cargo1);
        fleet[1] = new MiningShip((short)1002, false, 'B', cargo2);

        for (SpaceVessel vessel : fleet) {
            MiningShip ship = (MiningShip) vessel;

            System.out.println("Total Ore Weight: "
                    + ship.calculateTotalOreWeight() + " kg");

            System.out.println("Heaviest Container: "
                    + ship.findHeaviestContainer() + " kg");

            System.out.println("-------------------------");
        }

        // Total Fleet Value can exceed 40 billion
        long totalFleetValue = 45000000000L;
        System.out.println("Total Fleet Value: " + totalFleetValue + " credits");
    }
}