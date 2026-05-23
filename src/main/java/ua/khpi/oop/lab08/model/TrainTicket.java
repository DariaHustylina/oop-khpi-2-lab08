package ua.khpi.oop.lab08.model;

public final class TrainTicket implements TravelItem {
    private static final long serialVersionUID = 1L;
    private final String destination;
    private final String departureDate;
    private final double price;

    public TrainTicket(String destination, String departureDate, double price) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Маршрут або призначення не може бути порожнім");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Вартість квитка не може бути від'ємною");
        }
        this.destination = destination;
        this.departureDate = departureDate;
        this.price = price;
    }

    @Override
    public String toTextLine() {
        return String.join(";", "TRAIN", destination, departureDate, String.valueOf(price));
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Поїзд: " + destination + " (Відправлення: " + departureDate + ", Вартість: " + price + ")";
    }
}