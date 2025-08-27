package com.sunmisola.sut;

public class GeometryUtil {
    public static double areaOfCircle(double radius){
        return Math.PI * radius * radius;
    }
    public static double areaOfTriangle(double base, double height){
        return 0.5 * base * height;
    }
    public static double areaOfSquare(double side){
        return side * side;
    }
}
