public class ThreeDice3 {
    public static void main(String[] args) {
        Dice6 d1, d2, d3;

        d1 = new Dice6();
        d2 = new Dice6();
        d3 = new Dice6();

        // สั่งให้ออบเจกต์ลูกเต๋าแต่ละลูกทำการสุ่มแต้มด้วยตัวเอง
        d1.roll();
        d2.roll();
        d3.roll();

        // แสดงผลลัพธ์
        System.out.println(d1.getScore() + " " + d2.getScore() + " " + d3.getScore());

        // ตรวจสอบเงื่อนไขชนะ (เหมือนเดิม แต่เปลี่ยนมาเรียกผ่าน getScore())
        if ((d1.getScore() == d2.getScore() && d2.getScore() == d3.getScore()) ||
                (d1.getScore() % 2 == 1 && d2.getScore() % 2 == 1 && d3.getScore() % 2 == 1) ||
                (d1.getScore() % 2 == 0 && d2.getScore() % 2 == 0 && d3.getScore() % 2 == 0))
        {
            System.out.println("You win.");
        }
        else {
            System.out.println("You lose.");
        }
    }
}