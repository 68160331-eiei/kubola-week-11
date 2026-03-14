public class ThreeDice4 {
    private Dice7 d1;
    private Dice7 d2;
    private Dice7 d3;

    // Constructor: ทำหน้าที่เตรียมลูกเต๋า 3 ลูกทันทีที่สร้างเกม
    public ThreeDice4() {
        d1 = new Dice7();
        d2 = new Dice7();
        d3 = new Dice7();
    }

    public void play() {
        d1.roll();
        d2.roll();
        d3.roll();

        System.out.println(d1.getScore() + " " + d2.getScore() + " " + d3.getScore());

        // ตรวจสอบเงื่อนไข ชนะ/แพ้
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