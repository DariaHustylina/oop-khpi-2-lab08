package ua.khpi.oop.lab08.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab08.model.HotelBooking;

class TravelPlanTest {
    @Test
    void shouldAddItemAndVerifySize() {
        TravelPlan plan = new TravelPlan();
        plan.addItem(new HotelBooking("Hilton", "2026-06-10", 3500.0));

        assertEquals(1, plan.size());
        assertEquals(3500.0, plan.getItems().get(0).getPrice());
    }
}