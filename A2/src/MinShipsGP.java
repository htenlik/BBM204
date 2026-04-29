import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MinShipsGP {
    private final ArrayList<Integer> artifactsFound = new ArrayList<>();
    // Weight of artifacts as list will be provided in the input file, and the list
    // should be populated using this format.
    // [3,2,3,4,5,4]

    public ArrayList<Integer> getArtifactsFound() {
        return artifactsFound;
    }

    MinShipsGP(ArrayList<Integer> artifactsFound) {
        this.artifactsFound.addAll(artifactsFound);
    }

    public OptimalShipSolution optimalArtifactCarryingAlgorithm() {
        int shipCapacity = 100;
        ArrayList<Integer> artifacts = new ArrayList<>(artifactsFound);

        artifacts.sort(Collections.reverseOrder());

        ArrayList<Integer> remainingCapacities = new ArrayList<>();

        for (int weight : artifacts) {
            boolean placed = false;

            for (int i = 0; i < remainingCapacities.size(); i++) {
                if (remainingCapacities.get(i) >= weight) {
                    remainingCapacities.set(i, remainingCapacities.get(i) - weight);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                remainingCapacities.add(shipCapacity - weight);
            }
        }

        int minShips = remainingCapacities.size();
        return new OptimalShipSolution(artifactsFound, minShips);
    }

}
