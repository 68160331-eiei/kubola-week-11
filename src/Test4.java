public class Test4 {
    public static void main(String[] args) {
        Rectangle1 r1 = new Rectangle1();

        // ใช้เมธอด set แทนการกำหนดค่าที่ตัวแปรโดยตรง
        r1.setLength(4);
        r1.setWidth(6);

        // แสดงผลโดยการเรียกใช้ Getter และเมธอดคำนวณ
        System.out.println("Rectangle: length = " + r1.getLength() + " width = " + r1.getWidth());
        System.out.println("area = " + r1.getArea());
        System.out.println("perimeter = " + r1.getPerimeter());
    }
}