public class Deal {
    public static void main(String[] args) {
        int player = Integer.parseInt(args[0]);

        if (player < 1 || player > 10) {
            System.out.println("Number of players must be between 1 and 10.");
            return;
        }

        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        int deckSize = suits.length * ranks.length;
        String[] deck = new String[deckSize];
        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[i * ranks.length + j] = ranks[j] + " of " + suits[i];
            }
        }

        for (int i = 0; i < deckSize; i++) {
            int r = i + (int) (Math.random() * (deckSize - i));
            String temp = deck[i];
            deck[i] = deck[r];
            deck[r] = temp;
        }

        for (int i = 0; i < player; i++) {
            System.out.println("Player " + (i + 1) + ":");
            for (int j = 0; j < 5; j++) {
                System.out.println(deck[i * 5 + j]);
            }
            System.out.println("\n");
        }
    }
}
