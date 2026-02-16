package AssignmentDos;

public class Rectangle implements Shape{
    double length;
    double height;
    
    public Rectangle(double leng, double heid){
        length = leng;
        height = heid;
    }

    public double getArea(){
        return length * height;
    }

    public double getPerimeter(){
        return 2 * (length + height);
    }
}
