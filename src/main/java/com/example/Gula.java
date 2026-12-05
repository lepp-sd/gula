/*
 * File: Gula.java
 * Author: Lengyel Péter
 * Copyright: 2026, Lengyel Péter
 * Group: IIE
 * Date: 2026-12-05
 * Github: https://github.com/lepp-sd/
 * Licenc: MIT
 */

package com.example;

public class Gula {
    private double side;
    private double height;
    private double volume;

    public Gula() {
    }

    public Gula(double side, double height) {
        this.side = side;
        this.height = height;
    }

    public void calcVolume() {
        volume = side * side * height / 3.0;
    }

    public boolean isValidNumber() {
        return Double.isFinite(side) && Double.isFinite(height) && side > 0 && height > 0;
    }

    public double getSide() {
        return side;
    }

    public double getHeight() {
        return height;
    }

    public double getVolume() {
        return volume;
    }

    public void setSide(double side) {
        this.side = side;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}
