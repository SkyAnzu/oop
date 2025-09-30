public class RollLoadedDie {
    public static void main(String[] args) {
        double random = Math.random();
        int die;
        if (random < 1.0/8.0) {
            die = 1;
        } else if (random < 2.0/8.0) {
            die = 2;
        } else if (random < 3.0/8.0) {
            die = 3;
        } else if (random < 4.0/8.0) {
            die = 4;
        } else if (random < 5.0/8.0) {
            die = 5;
        } else {
            die = 6;
        }
        System.out.println(die);
    }
}
