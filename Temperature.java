public class Temperature {
    double celsius;
    public Temperature(double celsius){
        this.celsius=celsius;
    }
    public double toFahrenheit(){
        return (celsius * 9/5) + 32;
    }
    public void display(){

        System.out.println("total salary is :"+toFahrenheit());
    }
    public static void main(String[]args){
        Temperature temp=new Temperature(34);
        temp.display();
    }
}
