package ua.khpi.oop.lab08.demo;

import java.nio.file.Path;
import ua.khpi.oop.lab08.exception.InvalidTravelDataException;
import ua.khpi.oop.lab08.model.*;
import ua.khpi.oop.lab08.persistence.TravelFileManager;
import ua.khpi.oop.lab08.service.TravelPlan;

public class Main {
    public static void main(String[] args) {
        TravelPlan plan = new TravelPlan();
        plan.addItem(new HotelBooking("Hilton", "2026-06-10", 3500.0));
        plan.addItem(new TrainTicket("Львів-Варшава", "2026-06-09", 850.0));
        plan.addItem(new MuseumPass("музей Коперніка", "2026-06-11", 650.0));

        TravelFileManager fileManager = new TravelFileManager();
        Path textPath = Path.of("build", "lab08", "travel_plan.txt");
        Path binaryPath = Path.of("build", "lab08", "travel_plan.bin");

        try {
            // Текстове збереження та відновлення
            fileManager.saveAsText(plan, textPath);
            TravelPlan restoredFromText = fileManager.loadFromText(textPath);

            // Серіалізація та десеріалізація
            fileManager.serialize(restoredFromText, binaryPath);
            TravelPlan restoredFromBinary = fileManager.deserialize(binaryPath);

            System.out.println("Елементи подорожі після повної десеріалізації:");
            restoredFromBinary.getItems().forEach(System.out::println);

        } catch (InvalidTravelDataException exception) {
            System.err.println("Логічна помилка даних: " + exception.getMessage());
        } catch (Exception exception) {
            System.err.println("Неочікувана помилка вводу/виводу: " + exception.getMessage());
        }
    }
}