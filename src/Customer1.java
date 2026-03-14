public class Customer1 {
    private int id;
    private Fullname1 name;
    private String tel;

    public Customer1(int id, Fullname1 name, String tel) {
        this.id = id;
        this.name = name;
        this.tel = tel;
    }

    public int getId() {
        return id;
    }

    public Fullname1 getName() {
        return name;
    }

    public String getTel() {
        return tel;
    }
}