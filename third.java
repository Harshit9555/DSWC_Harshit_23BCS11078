class DNASequencer {

    private StringBuilder dnaSequence;

    // Constructor with initial capacity
    public DNASequencer(int expectedSize) {
        dnaSequence = new StringBuilder(expectedSize);
    }

    // Efficiently ingest sensor data
    public void ingestSequence(char[] sensorData) {
        for (char ch : sensorData) {
            dnaSequence.append(ch);
        }
    }

    // Replace first occurrence of target with replacement
    public void mutateDNA(String target, String replacement) {

        int index = dnaSequence.indexOf(target);

        if (index != -1) {
            dnaSequence.replace(
                    index,
                    index + target.length(),
                    replacement
            );
        }
    }

    // Get final DNA sequence
    public String getSequence() {
        return dnaSequence.toString();
    }

    // Display sequence
    public void displaySequence() {
        System.out.println(dnaSequence);
    }
}

public class third {
    public static void main(String[] args) {

        // Preallocate capacity for 100,000 characters
        DNASequencer sequencer = new DNASequencer(100000);

        char[] sensorData = {
                'A', 'C', 'T', 'G',
                'A', 'A', 'C', 'T',
                'G', 'G'
        };

        sequencer.ingestSequence(sensorData);

        System.out.println("Original DNA:");
        sequencer.displaySequence();

        sequencer.mutateDNA("AACT", "TTGA");

        System.out.println("\nAfter Mutation:");
        sequencer.displaySequence();
    }
}