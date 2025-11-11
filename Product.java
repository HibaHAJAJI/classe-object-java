public class Product {
int id;
String name;
double price;
public Product(int id,String nom,double price){
    this.id=id;
    this.name=nom;
    this.price=price;
}
public void  displayProduct(){
    System.out.println("id :" +id);
    System.out.println("name :"+name);
    System.out.println("price :"+price);
}
    public static void main (String []args){
    Product pruduit =new Product(101,"laptop",8500.0);
    pruduit.displayProduct();
    }
}
