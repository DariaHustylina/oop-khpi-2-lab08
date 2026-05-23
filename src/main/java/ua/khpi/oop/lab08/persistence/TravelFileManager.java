package ua.khpi.oop.lab08.persistence;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import ua.khpi.oop.lab08.exception.InvalidTravelDataException;
import ua.khpi.oop.lab08.model.*;
import ua.khpi.oop.lab08.service.TravelPlan;

public class TravelFileManager {

    public void saveAsText(TravelPlan plan, Path path) throws IOException {
        ensureParentDirectory(path);
        List<String> lines = plan.getItems().stream()
                .map(TravelItem::toTextLine)
                .toList();
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public TravelPlan loadFromText(Path path) throws IOException, InvalidTravelDataException {
        TravelPlan plan = new TravelPlan();
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        int lineNumber = 1;

        for (String line : lines) {
            if (line.isBlank()) {
                lineNumber++;
                continue;
            }
            String[] parts = line.split(";", -1);
            if (parts.length != 4) {
                throw new InvalidTravelDataException("Некоректна кількість полів у рядку " + lineNumber);
            }
            try {
                double price = Double.parseDouble(parts[3]);
                switch (parts[0]) {
                    case "HOTEL" -> plan.addItem(new HotelBooking(parts[1], parts[2], price));
                    case "TRAIN" -> plan.addItem(new TrainTicket(parts[1], parts[2], price));
                    case "MUSEUM" -> plan.addItem(new MuseumPass(parts[1], parts[2], price));
                    default -> throw new IllegalArgumentException("Невідомий тип запису: " + parts[0]);
                }
            } catch (RuntimeException exception) {
                throw new InvalidTravelDataException("Помилка даних предметної області у рядку " + lineNumber, exception);
            }
            lineNumber++;
        }
        return plan;
    }

    public void serialize(TravelPlan plan, Path path) throws IOException {
        ensureParentDirectory(path);
        try (ObjectOutputStream outputStream = new ObjectOutputStream(Files.newOutputStream(path))) {
            outputStream.writeObject(plan);
        }
    }

    public TravelPlan deserialize(Path path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream inputStream = new ObjectInputStream(Files.newInputStream(path))) {
            return (TravelPlan) inputStream.readObject();
        }
    }

    private void ensureParentDirectory(Path path) throws IOException {
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
    }
}