package com.geometry.shapes3d;

public class Cube implements Shape3D {
    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }

    @Override
    public double getSurfaceArea() {
        return 6 * side * side;
    }

    public double getSide() { return side; }
}