package com.hit.dm;

import java.io.Serializable;

/**
 * Represents a ride with passengers.
 */
public class Ride implements Serializable {

    private String id;
    private double startX;
    private double startY;
    private double endX;
    private double endY;

    public Ride(String id, double startX, double startY, double endX, double endY) {
        this.id = id;
        this.startX = startX;
        this.startY = startY;
        this.endX = endX;
        this.endY = endY;
    }

    public String getId() {
        return id;
    }

    public double getStartX() {
        return startX;
    }

    public double getStartY() {
        return startY;
    }

    public double getEndX() {
        return endX;
    }

    public double getEndY() {
        return endY;
    }

    @Override
    public String toString() {
        return "Ride{id='" + id + "', from=(" + startX + "," + startY + "), to=(" + endX + "," + endY + ")}";
    }
}