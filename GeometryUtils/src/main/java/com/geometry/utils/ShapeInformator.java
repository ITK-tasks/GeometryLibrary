package com.geometry.utils;

import com.geometry.shapes.Shape;

public class ShapeInformator {

    public static String getAreaInfo(Shape shape) {
        return String.format("Площадь: %.2f кв. ед.", shape.getArea());
    }

    public static double getAreaRatio(Shape shape1, Shape shape2) {
        if (shape2.getArea() == 0) return Double.NaN;
        return shape1.getArea() / shape2.getArea();
    }

}
