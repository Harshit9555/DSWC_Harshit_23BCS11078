class ColonyGridPowerManager {

    // Single byte to store the state of all 8 sectors
    private byte sectorStates = 0;

    // Turn ON a sector
    public void turnOnSector(int sectorIndex) {
        sectorStates = (byte) (sectorStates | (1 << sectorIndex));
    }

    // Turn OFF a sector
    public void turnOffSector(int sectorIndex) {
        sectorStates = (byte) (sectorStates & ~(1 << sectorIndex));
    }

    // Check if a sector is ON
    public boolean isSectorOn(int sectorIndex) {
        return (sectorStates & (1 << sectorIndex)) != 0;
    }

    // Display all sector states
    public void displaySectorStates() {
        System.out.print("Sector States: ");
        for (int i = 7; i >= 0; i--) {
            System.out.print((sectorStates >> i) & 1);
        }
        System.out.println();
    }
}

public class second {
    public static void main(String[] args) {

        ColonyGridPowerManager manager = new ColonyGridPowerManager();

        // Turn ON sectors 0, 3, and 7
        manager.turnOnSector(0);
        manager.turnOnSector(3);
        manager.turnOnSector(7);

        manager.displaySectorStates();

        System.out.println("Sector 0 ON? " + manager.isSectorOn(0));
        System.out.println("Sector 2 ON? " + manager.isSectorOn(2));
        System.out.println("Sector 7 ON? " + manager.isSectorOn(7));

        // Turn OFF sector 3
        manager.turnOffSector(3);

        manager.displaySectorStates();

        System.out.println("Sector 3 ON? " + manager.isSectorOn(3));
    }
}