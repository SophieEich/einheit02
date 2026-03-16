package einheit03;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotelImporter {        // ← opening brace of the class

    public List<Hotel> loadHotelsFromFile() {   // ← method starts here
        ArrayList<Hotel> hotels = new ArrayList<>();
        String path = "src/main/resources/hotels.txt";

        try {
            Scanner sc = new Scanner(new File(path));

            if (sc.hasNextLine()) {
                sc.nextLine();
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                String[] parts = line.split(",");

                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].replace("\"", "").trim();
                }

                Hotel hotel = new Hotel(
                        Integer.parseInt(parts[0]),
                        parts[1],
                        parts[2],
                        parts[3],
                        parts[4],
                        parts[5],
                        parts[6],
                        parts[7],
                        parts[8],
                        Integer.parseInt(parts[9]),
                        Integer.parseInt(parts[10])
                );

                hotels.add(hotel);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        return hotels;
    }

}
