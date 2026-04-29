import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CampusNavigatorNetwork implements Serializable {
    static final long serialVersionUID = 11L;
    public double averageCartSpeed;
    public final double averageWalkingSpeed = 1000 / 6.0;
    public int numCartLines;
    public Station startPoint;
    public Station destinationPoint;
    public List<CartLine> lines;

    /**
     * Write the necessary Regular Expression to extract string constants from the fileContent
     * @return the result as String
     */
    public String getStringVar(String varName, String fileContent) {
        // TODO: Your code goes here
        Pattern p = Pattern.compile("[\\t ]*" + varName + "[\\t ]*=[\\t ]*\"([^\"]*)\"");
        Matcher m = p.matcher(fileContent);

        if (m.find()) {
            return m.group(1);
        }

        return "";
    }

    /**
     * Write the necessary Regular Expression to extract floating point numbers from the fileContent
     * Your regular expression should support floating point numbers with an arbitrary number of
     * decimals or without any (e.g. 5, 5.2, 5.02, 5.0002, etc.).
     * @return the result as Double
     */
    public Double getDoubleVar(String varName, String fileContent) {
        // TODO: Your code goes here
        Pattern p = Pattern.compile("[\\t ]*" + varName + "[\\t ]*=[\\t ]*([0-9]+(\\.[0-9]+)?)");
        Matcher m = p.matcher(fileContent);

        if (m.find()) {
            return Double.parseDouble(m.group(1));
        }

        return 0.0;
    }

    public int getIntVar(String varName, String fileContent) {
        Pattern p = Pattern.compile("[\\t ]*" + varName + "[\\t ]*=[\\t ]*([0-9]+)");
        Matcher m = p.matcher(fileContent);
        if(m.find()) {
            return Integer.parseInt(m.group(1));
        }
        return 0;
    }

    /**
     * Write the necessary Regular Expression to extract a Point object from the fileContent
     * points are given as an x and y coordinate pair surrounded by parentheses and separated by a comma
     * @return the result as a Point object
     */
    public Point getPointVar(String varName, String fileContent) {
        Pattern p = Pattern.compile("[\\t ]*" + varName + "[\\t ]*=[\\t ]*\\([\\t ]*([0-9]+)[\\t ]*,[\\t ]*([0-9]+)[\\t ]*\\)");
        Matcher m = p.matcher(fileContent);

        if (m.find()) {
            int x = Integer.parseInt(m.group(1));
            int y = Integer.parseInt(m.group(2));
            return new Point(x, y);
        }
        return new Point(0, 0);
    }

    /**
     * Function to extract the cart lines from the fileContent by reading train line names and their 
     * respective stations.
     * @return List of CartLine instances
     */
    public List<CartLine> getCartLines(String fileContent) {
        List<CartLine> cartLines = new ArrayList<>();

        // TODO: Your code goes here
        Pattern pattern = Pattern.compile("cart_line_name[\\t ]*=[\\t ]*\"([^\"]*)\"");
        Matcher patternMatcher = pattern.matcher(fileContent);

        Pattern stationsPattern = Pattern.compile("cart_line_stations[\\t ]*=[\\t ]*((\\([\\t ]*[0-9]+[\\t ]*,[\\t ]*[0-9]+[\\t ]*\\)[\\t ]*)+)");
        Matcher stationsMatcher = stationsPattern.matcher(fileContent);

        List<String> names = new ArrayList<>();
        List<String> stationLists = new ArrayList<>();

        while (patternMatcher.find()) {
            names.add(patternMatcher.group(1));
        }

        while (stationsMatcher.find()) {
            stationLists.add(stationsMatcher.group(1));
        }

        for (int i = 0; i < names.size() && i < stationLists.size(); i++) {
            String name = names.get(i);
            String stationListStr = stationLists.get(i);

            Pattern stationPattern = Pattern.compile("\\([\\t ]*([0-9]+)[\\t ]*,[\\t ]*([0-9]+)[\\t ]*\\)");
            Matcher stationMatcher = stationPattern.matcher(stationListStr);

            List<Station> stations = new ArrayList<>();
            int stationCount = 1;

            while (stationMatcher.find()) {
                int x = Integer.parseInt(stationMatcher.group(1));
                int y = Integer.parseInt(stationMatcher.group(2));
                Point point = new Point(x, y);
                Station station = new Station(point, name + " Station " + stationCount);
                stations.add(station);
                stationCount++;
            }

            if (!stations.isEmpty()) {
                cartLines.add(new CartLine(name, stations));
            }
        }
        return cartLines;
    }

    /**
     * Function to populate the given instance variables of this class by calling the functions above.
     */
    public void readInput(String filename) {

        // TODO: Your code goes here
        try {
            String fileContent = new String(Files.readAllBytes(Paths.get(filename)));

            this.numCartLines = getIntVar("num_cart_lines", fileContent);
            double cartSpeedKmh = getDoubleVar("average_cart_speed", fileContent);
            this.averageCartSpeed = cartSpeedKmh * 1000.0 / 60.0;
            Point startCoords = getPointVar("starting_point", fileContent);
            this.startPoint = new Station(startCoords, "Starting Point");

            Point destCoords = getPointVar("destination_point", fileContent);
            this.destinationPoint = new Station(destCoords, "Final Destination");

            this.lines = getCartLines(fileContent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
