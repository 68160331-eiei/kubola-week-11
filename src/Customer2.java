public class Customer2 {
    private int id;
    private Fullname2 name;
    private String tel;

    public Customer2(int id, Fullname2 name, String tel) {
        this.id = id;
        this.name = name;
        this.tel = tel;
    }

    public void display() {
        System.out.print(id + " ");
        name.display();
        System.out.println(" " + tel);
    }
}