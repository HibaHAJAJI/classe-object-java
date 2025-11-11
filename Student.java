public class Student {
    String name;
    int age;
    String garde;
    public Student(String nom, int age, String gard){
        this.name =nom;
        this.age=age;
        this.garde = gard;

    }
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Garde: " + garde);
    }
    public  static void main(String[] args) {
        Student s1 = new Student("Hiba",21,"A");
        s1.displayInfo();
}

}

