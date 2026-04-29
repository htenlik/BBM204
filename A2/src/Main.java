import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        if (args.length < 2) {
            System.out.println("Error: Please provide input files for both Safe-lock and Artifact problems.");
            return;
        }

        /** Safe-lock Opening Algorithm Below **/


        System.out.println("##Initiate Operation Safe-lock##");

        File safeLockFile = new File(args[0]);
        Scanner scanner = new Scanner(safeLockFile);


        try{
            int n = Integer.parseInt(scanner.nextLine());
        }catch (NumberFormatException e) {

        }

        ArrayList<ArrayList<Integer>> safes = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            line = line.replaceAll("\\[|\\]", "");
            String[] parts = line.split(",");
            int complexity = Integer.parseInt(parts[0].trim());
            int scrolls = Integer.parseInt(parts[1].trim());

            ArrayList<Integer> pair = new ArrayList<>();
            pair.add(complexity);
            pair.add(scrolls);
            safes.add(pair);
        }
        scanner.close();

        MaxScrollsDP maxScrollsDP = new MaxScrollsDP(safes);
        OptimalScrollSolution scrollSolution = maxScrollsDP.optimalSafeOpeningAlgorithm();
        scrollSolution.printSolution(scrollSolution);

        // TODO: Your code goes here
        // You are expected to read the file given as the first command-line argument to read
        // safes arriving each minute. Then, use this data to instantiate a
        // OptimalScrollSolution object. You need to call optimalSafeOpeningAlgorithm() method
        // of your MaxScrollsDP object to get the solution, and finally print it using
        // printSolution() method of OptimalScrollSolution object.
        System.out.println("##Operation Safe-lock Completed##");

        /** Operation Artifact Algorithm Below **/

        System.out.println("##Initiate Operation Artifact##");

        File artifactFile = new File(args[1]);
        scanner = new Scanner(artifactFile);

        String line = scanner.nextLine().trim();
        line = line.replaceAll("\\[|\\]", "");
        String[] weightsStr = line.split(",");
        ArrayList<Integer> artifacts = new ArrayList<>();

        for (String weight : weightsStr) {
            artifacts.add(Integer.parseInt(weight.trim()));
        }
        scanner.close();

        MinShipsGP minShipsGP = new MinShipsGP(artifacts);
        OptimalShipSolution shipSolution = minShipsGP.optimalArtifactCarryingAlgorithm();
        shipSolution.printSolution(shipSolution);
        // TODO: Your code goes here
        // You are expected to read the file given as the second command-line argument to read
        // each artifact. Then, use this data to instantiate an OptimalShipSolution object.
        // You need to call optimalArtifactCarryingAlgorithm() method
        // of your MinShipsGP object to get the solution, and finally print it using
        // printSolution() method of OptimalShipSolution object.
        System.out.print("##Operation Artifact Completed##");

    }
}