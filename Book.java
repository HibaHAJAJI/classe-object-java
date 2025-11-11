public class Book {
    String title;
    String author;
    int price;
    public Book(String title,String author,int price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
    public void display(){
        System.out.println("titre :"+title+" auteur :"+author+" price :"+price+"Dh");
    }
    public static void main(String[]args){
        Book book1=new Book("la maison vide","laurent",150);
        Book book2=new Book("La princess","jolie",265);
        Book book3=new Book("la maison vide","laurent",300);
        book1.display();
        book2.display();
        book3.display();
    }
}
