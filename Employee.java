public class Employee {
    String name;
    double salary;
    public Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    public double annualSalary(){
        return salary*12;
    }
    public void display(){
        System.out.println(" name is :"+name);
        System.out.println("total salary is :"+annualSalary()+"Dh");
    }
    public static void main(String[]args){
        Employee em=new Employee("jad",2500);
        em.display();
    }
}
