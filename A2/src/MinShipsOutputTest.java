import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class MinShipsOutputTest {
    private static final String INPUT_FILENAME = "tests_io/MinShipsTest/input/input_";
    private static final String OUTPUT_FILENAME = "tests_io/MinShipsTest/output/output_";

    public static void main(String[] args) throws IOException {
        double total = 0;
        for (int i = 0; i < 10; i++) {
            String inputFilename = INPUT_FILENAME +  (i) + ".dat";
            String[] expectedOutput = Files.readAllLines(Paths.get(OUTPUT_FILENAME + (i) + ".txt")).toArray(new String[0]);
            total += checkOutput(inputFilename, expectedOutput, i);
        }
        System.out.println(total / 10.0);
    }

    private static double checkOutput(String inputFilename, String[] expectedOutput, int testNumber) throws IOException {

        String[] arguments = {"tests_io/MinShipsTest/input/input_1.dat", inputFilename};

        int correct = 0;

        // Suppress out
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));

        // Run and record
        Main.main(arguments);
        String recordedOutput = baos.toString().trim();
        String[] outputLines = recordedOutput.split("\n");

        ArrayList<String> output = new ArrayList<>();

        boolean flag = false;

        for (int i = 0; i < outputLines.length; i++) {
            String line = outputLines[i].trim();

            if (line.contains("##Initiate Operation Artifact##")) {
                flag = true;
            }
            if (line.contains("##Operation Artifact Completed##")) {
                output.add(line);
                flag = false;
            }

            if (flag) output.add(line);
        }

        for (int i = 0; i < output.size(); i++) {
            if (output.get(i).equals(expectedOutput[i])) {
                correct++;
            }
        }

        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out)));

        return correct / (double) expectedOutput.length;
    }


}


