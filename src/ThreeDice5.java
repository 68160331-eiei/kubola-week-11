public class ThreeDice5 {
    private Dice8 d1;
    private Dice8 d2;
    private Dice8 d3;
    private int total;

    public ThreeDice5() {
        d1 = new Dice8();
        d2 = new Dice8();
        d3 = new Dice8();
    }

    public void play() {
        rollDices();        // 1. ทอดลูกเต๋า
        showDiceScore();    // 2. แสดงแต้ม
        addDiceScore();     // 3. รวมแต้ม
        showGameResult();   // 4. แสดงผลแพ้ชนะ
    }

    private void rollDices() {
        d1.roll();
        d2.roll();
        d3.roll();
    }

    private void showDiceScore() {
        System.out.println(d1.getScore() + " " + d2.getScore() + " " + d3.getScore());
    }

    private void addDiceScore() {
        total = d1.getScore() + d2.getScore() + d3.getScore();
    }

    private void showGameResult() {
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