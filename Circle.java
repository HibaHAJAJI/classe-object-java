public class Circle {
    double radius;

public Circle(double radius){
    this.radius=radius;
}
public double getArea(){
double area=Math.PI*radius*radius;
return area;
}
public double getCircumference(){
    double circum=2*Math.PI*radius;
    return circum;
}
public void display(){
    System.out.println("getArea is :"+getArea());
    System.out.println("getCircumference is :"+getCircumference());

}
public static void main(String[]args){
    Circle circle=new Circle(6);
    circle.display();

}
}
