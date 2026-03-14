public class ThreeDice2 {

    public static void main(String[] args) {
        // ประกาศตัวแปรออบเจกต์ d1, d2, d3 และตัวแปรเก็บแต้มรวม
        Dice5 d1, d2, d3;
        int total;

        // สร้างออบเจกต์ (Instantiation)
        d1 = new Dice5();
        d2 = new Dice5();
        d3 = new Dice5();

        // สุ่มแต้มและเก็บค่าลงในฟิลด์ score ของแต่ละออบเจกต์
        d1.score = (int)(Math.random() * 6) + 1;
        d2.score = (int)(Math.random() * 6) + 1;
        d3.score = (int)(Math.random() * 6) + 1;

        // แสดงแต้มของลูกเต๋าทั้ง 3 ลูก
        System.out.println(d1.score + " " + d2.score + " " + d3.score);

        // คำนวณแต้มรวม
        total = d1.score + d2.score + d3.score;

        // ตรวจสอบเงื่อนไขชนะ
        if ((d1.score == d2.score && d2.score == d3.score) || // เหมือนกันทั้ง 3
                (d1.score % 2 == 1 && d2.score % 2 == 1 && d3.score % 2 == 1) || // คี่ทั้งหมด
                (d1.score % 2 == 0 && d2.score % 2 == 0 && d3.score % 2 == 0))   // คู่ทั้งหมด
        {
            System.out.println("You win.");
        }
        else {
            System.out.println("You lose.");
        }
    }
}