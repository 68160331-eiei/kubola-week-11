public class Dice6 {
    private int score; // private เพื่อไม่ให้คลาสอื่นแก้ไขค่าโดยตรงได้

    // เมธอดสำหรับทอดลูกเต๋า (สุ่มแต้ม)
    public void roll() {
        score = (int)(Math.random() * 6) + 1;
    }

    // เมธอดสำหรับดึงค่าแต้มออกมาใช้งาน
    public int getScore() {
        return score;
    }
}