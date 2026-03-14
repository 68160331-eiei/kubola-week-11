public class ThreeDice1 {

    public static void main(String[] args) {

        int dice1, dice2, dice3;

        // สุ่มเลขลูกเต๋า 1-6 ทั้ง 3 ลูก
        dice1 = (int)(Math.random() * 6) + 1;
        dice2 = (int)(Math.random() * 6) + 1;
        dice3 = (int)(Math.random() * 6) + 1;

        // แสดงผลลัพธ์ที่สุ่มได้
        System.out.println(dice1 + " " + dice2 + " " + dice3);

        // เงื่อนไขชนะ:
        // 1. เลขเหมือนกันทั้ง 3 ลูก
        // 2. เป็นเลขคี่ทั้งหมด
        // 3. เป็นเลขคู่ทั้งหมด
        if ((dice1 == dice2 && dice2 == dice3) ||
                (dice1 % 2 == 1 && dice2 % 2 == 1 && dice3 % 2 == 1) ||
                (dice1 % 2 == 0 && dice2 % 2 == 0 && dice3 % 2 == 0))
        {
            System.out.println("You win.");
        }
        else {
            System.out.println("You lose.");
        }
    }
}