public class Employee1 {
    private int id;
    private Fullname1 name;
    private double salary;

    public Employee1(int id, Fullname1 name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public Fullname1 getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}