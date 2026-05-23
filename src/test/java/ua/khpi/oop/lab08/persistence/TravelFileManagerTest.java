package ua.khpi.oop.lab08.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.khpi.oop.lab08.exception.InvalidTravelDataException;
import ua.khpi.oop.lab08.model.HotelBooking;
import ua.khpi.oop.lab08.service.TravelPlan;

class TravelFileManagerTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSaveAndLoadTextFormat() throws Exception {
        TravelPlan plan = new TravelPlan();
        plan.addItem(new HotelBooking("Premier Palace", "2026-07-01", 4500.0));

        TravelFileManager fileManager = new TravelFileManager();
        Path file = tempDir.resolve("travel_plan.txt");
        fileManager.saveAsText(plan, file);
        TravelPlan loaded = fileManager.loadFromText(file);

        assertEquals(1, loaded.size());
    }

    @Test
    void shouldThrowDomainExceptionForBrokenTextLine() throws Exception {
        Path file = tempDir.resolve("broken_plan.txt");
        Files.writeString(file, "HOTEL;InterContinental;2026-07-02", StandardCharsets.UTF_8);

        TravelFileManager fileManager = new TravelFileManager();
        assertThrows(InvalidTravelDataException.class, () -> fileManager.loadFromText(file));
    }
}