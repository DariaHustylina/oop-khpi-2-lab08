package ua.khpi.oop.lab08.model;

public final class HotelBooking implements TravelItem {
    private static final long serialVersionUID = 1L;
    private final String hotelName;
    private final String checkInDate;
    private final double price;

    public HotelBooking(String hotelName, String checkInDate, double price) {
        if (hotelName == null || hotelName.isBlank()) {
            throw new IllegalArgumentException("Назва готелю не може бути порожньою");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Вартість бронювання не може бути від'ємною");
        }
        this.hotelName = hotelName;
        this.checkInDate = checkInDate;
        this.price = price;
    }

    @Override
    public String toTextLine() {
        return String.join(";", "HOTEL", hotelName, checkInDate, String.valueOf(price));
    }

    @Override
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Готель: " + hotelName + " (Заїзд: " + checkInDate + ", Вартість: " + price + ")";
    }
}