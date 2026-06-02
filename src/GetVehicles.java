import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GetVehicles {

    /**
     * Reads vehicle data from a CSV file located at resources/vehicles.txt.
     * Expects CSV format: type,id,name,registration,isBooked,days,isSuv
     * @return A list of Vehicle objects (Car or DeliveryVan)
     */
    public List<Vehicle> readVehicles() {
        List<Vehicle> list = new ArrayList<>();
        File file = new File("resources/vehicles.txt");
        if (!file.exists()) {
            System.err.println("File not found: resources/vehicles.txt");
            return list;
        }

        try (Scanner scanner = new Scanner(file)) {
            // Check for and skip the header row if present
            if (scanner.hasNextLine()) {
                scanner.nextLine(); 
            }
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] part = line.split(",");
                // Ensure there are enough columns to parse correctly
                if (part.length < 7) continue;

                String type = part[0];
                String id = part[1];
                String name = part[2];
                String reg = part[3];
                boolean t = Boolean.parseBoolean(part[4]);
                int days = Integer.parseInt(part[5]);
                // SUV flag is at index 6
                boolean isSUV = Boolean.parseBoolean(part[6]);

                // Factory-like logic to create specific vehicle types based on the 'type' column
                switch (type.toLowerCase()) {
                    case "car":
                        Car c = new Car(id, name, reg, t, days, isSUV);
                        list.add(c);
                        break;
                    case "deliveryvan":
                        DeliveryVan d = new DeliveryVan(id, name, reg, t, days);
                        list.add(d);
                        break;
                }
            }
        } catch (FileNotFoundException | NumberFormatException e) {
            System.err.println("Error reading vehicles: " + e.getMessage());
        }

        return list;
    }
}
