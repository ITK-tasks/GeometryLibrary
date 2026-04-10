package com.geometry.shapes;

public class Triangle implements Shape{

    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideC, double sideB) {
        this.sideA = sideA;
        this.sideC = sideC;
        this.sideB = sideB;
    }


    @Override
    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }
}
