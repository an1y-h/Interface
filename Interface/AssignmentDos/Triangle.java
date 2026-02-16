package AssignmentDos;

public class Triangle {
    double sideOne;
    double sideTwo;
    double sideThree;
    double allSides;

     public Triangle(double sOne, double sTwo, double sThree){
        sideOne = sOne;
        sideTwo = sTwo;
        sideThree = sThree;
        allSides = (sideOne + sideTwo + sideThree) / 2;
     }

     public double getArea(){
        return Math.sqrt(allSides * (allSides - sideOne) * (allSides - sideTwo) * (allSides - sideThree));
     }

     public double getPerimeter(){
        return sideOne + sideTwo + sideThree;
     }
}
