package AssignmentDos;

public class Circle implements Shape{
    double radius;
    
    public Circle(double rad){
        radius = rad;
    }

    public double getArea(){
        return Math.PI * (radius*radius);
    }

    public double getPerimeter(){
        return 2 * Math.PI * radius;
    }
} 
