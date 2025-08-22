import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.*;
// import packages of Stream and collectors




public class TouristService {
    // declate List NewTourist as an arraylist,  make it static for accessing data acorss methods
    private static List<NewTourist> tourists = new ArrayList<>();


    
    // loadTourist method to read the tourist data from the file tourist.csv, using java8 streams
    //add exception handling

    public void loadTourists() {
        try (Stream<String> lines = Files.lines(Paths.get("tourist.csv"))) {
            tourists = lines.map(line -> line.split(","))
                    .map(data -> new NewTourist(data[0], data[1], data[2]))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Error loading tourist data: " + e.getMessage());
        }
    }

    public TouristService() {
        tourists = new ArrayList<>();
    }

    public void addTourist(NewTourist tourist) {
        tourists.add(tourist);
    }

    public List<NewTourist> getAllTourists() {
        return tourists;
    }

    public NewTourist getTouristByName(String name) {
        for (NewTourist tourist : tourists) {
            if (tourist.getName().equalsIgnoreCase(name)) {
                return tourist;
            }
        }
        return null;
    }
}
