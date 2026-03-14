public class GameSeven2 {


    public static void main(String[] args) {
        Dice2 d1, d2;
        int total;

        d1 = new Dice2();
        d2 = new Dice2();

        //d1.score = (int)(Math.random() * 6) + 1;
        d1.roll();
        //d2.score = (int)(Math.random() * 6) + 1;
        d2.roll();

        //System.out.println(d1.score + " " + d2.score);
        System.out.println(d1.getScore() + " " + d2.getScore());

        //total = d1.score + d2.score;
        total = d1.getScore() + d2.getScore();

        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }
}