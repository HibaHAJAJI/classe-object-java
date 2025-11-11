import java.util.Scanner;

public class Car {
String brand;
String model;
int year;
public Car(String brand,String model,int year){
    this.brand=brand;
    this.model=model;
    this.year=year;
}
public Car(){
    this.brand="renault";
    this.model="clio";
    this.year=2018;

}
public void displayCar(){
    System.out.println("un brand  :"+brand);
    System.out.println("un model  :"+model);
    System.out.println("year :"+year);
}
public static void main(String[]args){
    Car car=new Car("Dacia","logan",2019);
    car.displayCar();
    Car car2=new Car();
    car2.displayCar();


}
}
