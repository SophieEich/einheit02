package einheit03;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        // Call the method and save the result
        List<Hotel> hotels = loadHotelsFromFile();

        // Print all hotels
        for (Hotel hotel : hotels) {
            System.out.println(hotel);
        }

        System.out.println("Total hotels loaded: " + hotels.size());
    }

    public static List<Hotel> loadHotelsFromFile() {
        List<Hotel> hotels = new ArrayList<>();
        String path = "src/main/resources/hotels.txt";

        try {
            Scanner sc = new Scanner(new File(path));

            // Skip the header line
            if (sc.hasNextLine()) {
                sc.nextLine();
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                // 1. Split the line by comma
                String[] parts = line.split(",");

                // 2. Remove all " characters from each value
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].replace("\"", "").trim();
                }

                // 3. Create a Hotel object
                Hotel hotel = new Hotel(
                        Integer.parseInt(parts[0]),  // id
                        parts[1],                    // category
                        parts[2],                    // name
                        parts[3],                    // owner
                        parts[4],                    // contact
                        parts[5],                    // address
                        parts[6],                    // city
                        parts[7],                    // cityCode
                        parts[8],                    // phone
                        Integer.parseInt(parts[9]),  // noRooms
                        Integer.parseInt(parts[10])  // noBeds
                );

                // 4. Add to the list
                hotels.add(hotel);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        // 5. Return the finished list
        return hotels;
    }
}