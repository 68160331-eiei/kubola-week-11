public class Test2 {
    public static void main(String[] args) {
        Fullname2 f1 = new Fullname2("Jane", "Smith");
        Fullname2 f2 = new Fullname2("Robert", "Peterson");

        Employee2 e1 = new Employee2(111, f2, 20000);
        Customer2 c1 = new Customer2(101, f1, "0879208767");

        c1.display();
        e1.display();
    }
}