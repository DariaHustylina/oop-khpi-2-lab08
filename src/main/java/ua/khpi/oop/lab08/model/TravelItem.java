package ua.khpi.oop.lab08.model;
import java.io.Serializable;

public interface TravelItem extends Serializable {
    String toTextLine();
    double getPrice();
}