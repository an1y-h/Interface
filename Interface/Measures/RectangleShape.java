package Measures;

public class RectangleShape implements Measurable{
    private double length = 0.0; 
    private double width = 0.0;

    public RectangleShape (double len, double wid) {
        length = len; width = wid;
    }

    public double getMeasure(){
        return length * width;
    }
}
