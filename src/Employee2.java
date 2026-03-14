public class Employee2 {
    private int id;
    private Fullname2 name;
    private double salary;

    public Employee2(int id, Fullname2 name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.print(id + " ");
        name.display();
        System.out.println(" " + salary);
    }
}