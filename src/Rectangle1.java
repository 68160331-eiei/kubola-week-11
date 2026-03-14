public class Rectangle1 {
    // กำหนดตัวแปรเป็น private เพื่อป้องกันการเข้าถึงโดยตรงจากภายนอก
    private int width;
    private int length;

    // Setter สำหรับกำหนดค่า width
    public void setWidth(int width) {
        this.width = width;
    }

    // Setter สำหรับกำหนดค่า length
    public void setLength(int length) {
        this.length = length;
    }

    // Getter สำหรับดึงค่า width
    public int getWidth() {
        return width;
    }

    // Getter สำหรับดึงค่า length
    public int getLength() {
        return length;
    }

    // เมธอดสำหรับคำนวณพื้นที่
    public int getArea() {
        return length * width;
    }

    // เมธอดสำหรับคำนวณเส้นรอบรูป
    public int getPerimeter() {
        return (length * 2) + (width * 2);
    }
}