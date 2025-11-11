public class Rectangle {
    int width;
    int length;
    int area;
    public Rectangle(int width,int length) {
        this.width=width;
        this.length=length;

    }
    public int calculateArea(){
        area=width*length;
        return area;

    }
    public void display(){
        System.out.println("width of rectangle is: "+width);
        System.out.println("length of rectangle is: "+length);
        System.out.println("area of rectangle is :"+calculateArea());
    }
    public static void main(String[]args){
        Rectangle recto =new Rectangle(4,5);
        recto.display();
    }
}
