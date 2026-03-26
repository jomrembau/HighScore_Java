public class HighScore {
    public static void main(String[] args) {

        int highest_score = 0;
        int[] scores = new int[10];

        for (int i = 0; i < scores.length; i++) {
            scores[i] = randomNumber();
            if (scores[i] > highest_score) {
                highest_score = scores[i];
            }
        }

        System.out.println("\nHere are the scores:");
        for (int i : scores) {
            System.out.println("\n"+ i);
        }

        System.out.println("\nHighest Score: " + highest_score);


    }

    public static int randomNumber() {
        double value = Math.random() * 50000;
        return (int)value;
    }
}
