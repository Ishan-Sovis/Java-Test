

public class Main {
    public static void main(String[] args) {
        Circle circle1 = new Circle();

   
        System.out.println("Area is " +circle1.getArea() );
        System.out.println("Radius is " +circle1.getRadius());

        Circle circle2 = new Circle(2);
     
        System.out.println("Area is " +circle2.getArea() );
        System.out.println("Radius is " +circle2.getRadius());
        
    }
}

class Circle{
    private double radius;
    private String color;

    Circle() {
        radius =1;
        color ="blue";
    }
    Circle(double r){
        radius= r;
    }
    public double  getRadius(){
        return radius;
    }
    public double  getArea(){
        double Area = Math.PI*radius*radius;
        return Area;   
    }

}