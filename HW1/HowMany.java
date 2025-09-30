public class HowMany {
    public static void main(String[] args) {
        int n = args.length;
        System.out.println(n);
        System.out.println("cmd-line argument");
        if (n != 1) {
            System.out.println("s.");
        } else {
            System.out.println(".");
        }
    }
}
