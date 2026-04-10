package com.geometry.utils;

import com.geometry.shapes.Shape;

public class ShapeInformator {
    public static String getAreaInfo(Shape shape) {
        return String.format("Площадь: %.2f кв. ед.", shape.getArea());
    }
}
