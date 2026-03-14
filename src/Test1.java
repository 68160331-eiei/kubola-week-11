public class Test1 {
    public static void main(String[] args) {
        Fullname1 f1 = new Fullname1("Jane", "Smith");
        Fullname1 f2 = new Fullname1("Robert", "Peterson");

        Employee1 e1 = new Employee1(111, f2, 20000);
        Customer1 c1 = new Customer1(101, f1, "0879208767");

        System.out.println(
                c1.getId() + " " +
                        c1.getName().getFullname() + " " +
                        c1.getTel()
        );

        System.out.println(
                e1.getId() + " " +
                        e1.getName().getFullname() + " " +
                        e1.getSalary()
        );
    }
}