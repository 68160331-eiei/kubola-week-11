public class GameSeven3 {
    private Dice3 d1;
    private Dice3 d2;
    private int total;

    public GameSeven3() {
        d1 = new Dice3();
        d2 = new Dice3();
    }

    public void play() {
        d1.roll();
        d2.roll();

        System.out.println(d1.getScore() + " " + d2.getScore());

        total = d1.getScore() + d2.getScore();

        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");

    }
}
