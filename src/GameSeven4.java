public class GameSeven4 {
    private Dice4 d1;
    private Dice4 d2;
    private int total;

    public GameSeven4() {
        d1 = new Dice4();
        d2 = new Dice4();
    }

    public void play() {
        rollDices();

        showDiceScore();

        addDiceScore();


        showGameResult();
    }
    private void rollDices() {
        d1.roll();
        d2.roll();
    }
    private void showDiceScore() {
        System.out.println(d1.getScore() + " " + d2.getScore());
    }
    private void addDiceScore() {
        total = d1.getScore() + d2.getScore();
    }
    private void showGameResult() {
        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }
}



