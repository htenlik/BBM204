import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import java.io.IOException;
import java.util.Arrays;
import java.io.*;
import java.util.*;
import java.util.function.Consumer;

class Main {

    public static int[] readCSV(String filePath, int numRows) throws IOException {
        List<Integer> durations = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        int count = 0;

        br.readLine(); // Başlık satırını atla

        while ((line = br.readLine()) != null && count < numRows) {
            String[] values = line.split(","); // CSV virgülle ayrılmış olduğu için
            if (values.length > 2) { // En az 3 sütun olup olmadığını kontrol et
                try {
                    int duration = Integer.parseInt(values[2].trim()); // 3. sütundaki değeri al
                    durations.add(duration);
                    count++;
                } catch (NumberFormatException e) {
                    System.err.println("Geçersiz sayı formatı: " + values[2]);
                }
            }
        }
        br.close();

        return durations.stream().mapToInt(i -> i).toArray(); // Listeyi int[] dizisine çevir
    }

    public static void reverseArray(int[] array) {
        for (int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }
    }

    public static double measureSortTime(int[] data, Consumer<int[]> sortFunction,int d) {
        double totalTime = 0;
        for (int i = 0; i < 10; i++) {
            int[] dataCopy = data.clone(); // Dizinin bir kopyasını oluştur
            double startTime = System.nanoTime();
            sortFunction.accept(dataCopy); // Kopya üzerinde sıralama yap
            double endTime = System.nanoTime();
            totalTime += (endTime - startTime);
        }
        return totalTime / 10_000_000; // Toplam süreyi 10'a böl ve milisaniyeye çevir
    }

    public static int getMaxDigits(int[] A) {
        int max = Arrays.stream(A).max().orElse(0);
        return Integer.toString(max).length();
    }

    public static void main(String args[]) throws IOException {

        /*
        int[] sizes = {500,1000,2000,4000,8000,16000,32000,64000,128000,250000};

        for (int size : sizes) {
            int[] data = readCSV("TrafficFlowDataset.csv", size);
            int d = getMaxDigits(data); // Determine the number of digits in the largest number

            System.out.printf("radixSort: %.2f\n", measureSortTime(data, Sorting::combSort, d));

        }
        System.out.println("-------------------------------------------------");
        System.out.println("-------------------------------------------------");

        for (int size : sizes) {
            int[] data = readCSV("TrafficFlowDataset.csv", size);
            int d = getMaxDigits(data); // Determine the number of digits in the largest number

             Arrays.sort(data);
            System.out.printf("radixSort: %.2f\n", measureSortTime(data, Sorting::combSort, d));

        }
        System.out.println("-------------------------------------------------");
        System.out.println("-------------------------------------------------");


        for (int size : sizes) {
            int[] data = readCSV("TrafficFlowDataset.csv", size);
            int d = getMaxDigits(data); // Determine the number of digits in the largest number

            reverseArray(data);
            System.out.printf("radixSort: %.2f\n", measureSortTime(data, Sorting::combSort, d));

        }
        System.out.println("-------------------------------------------------");
        System.out.println("-------------------------------------------------");

*/


        // X axis data
        int[] inputAxis = {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000};

        // Create sample data for linear runtime
        double[][] yAxis = new double[8][10];
        yAxis[0] = new double[]{0.41, 0.1, 0.4, 1.49, 5.6, 22.51, 89.73, 360.98, 1478.85, 5714.82};
        yAxis[1] = new double[]{0.52, 1.07, 4.19, 16.8, 60.21, 236.04, 935.92, 3743.49, 15034.2, 57960.33};
        yAxis[2] = new double[]{0.04, 0.05, 0.03, 0.04, 0.07, 0.18, 0.39, 0.84, 1.82, 3.65};

        yAxis[3] = new double[]{0.02, 0.03, 0.02, 0.05, 0.1, 0.22, 0.48, 1.03, 2.34, 5.6};
        yAxis[4] = new double[]{0, 0, 0.01, 0.03, 0.06, 0.17, 0.47, 0.68, 1.46, 14.8};



        // Save the char as .png and show it
        showAndSaveChart("Reverse Sorted Input", inputAxis, yAxis);
    }

    public static void showAndSaveChart(String title, int[] xAxis, double[][] yAxis) throws IOException {
        // Create Chart
        XYChart chart = new XYChartBuilder().width(800).height(600).title(title)
                .yAxisTitle("Time in Milliseconds").xAxisTitle("Input Size").build();

        // Convert x axis to double[]
        double[] doubleX = Arrays.stream(xAxis).asDoubleStream().toArray();

        // Customize Chart
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        // Add a plot for a sorting algorithm

        chart.addSeries("Comb Sort", doubleX, yAxis[2]);
        chart.addSeries("Shell Sort", doubleX, yAxis[3]);
        chart.addSeries("Radix Sort", doubleX, yAxis[4]);




        // Save the chart as PNG
        BitmapEncoder.saveBitmap(chart, title + ".png", BitmapEncoder.BitmapFormat.PNG);

        // Show the chart
        new SwingWrapper(chart).displayChart();
    }
}
