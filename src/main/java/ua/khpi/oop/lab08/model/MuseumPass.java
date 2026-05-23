package ua.khpi.oop.lab08.model;

public final class MuseumPass implements TravelItem {
    private static final long serialVersionUID = 1L;
    private final String museumName;
    private final String visitDate;
    private final double price;

    public MuseumPass(String museumName, String visitDate, double price) {
        if (museumName == null || museumName.isBlank()) {
            throw new IllegalArgumentException("Назва музею не може бути порожньою");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Вартість квитка до музею не може бути від'ємною");
        }
        this.museumName = museumName;
        this.visitDate = visitDate;
        this.price = price;
    }

    @Override
    public String toTextLine() {
        return String.join(";", "MUSEUM", museumName, visitDate, String.valueOf(price));
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Музей: " + museumName + " (Дата візиту: " + visitDate + ", Вартість: " + price + ")";
    }
}