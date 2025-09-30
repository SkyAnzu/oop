public class Introduction {
    public static void main(String[] args) {
        System.out.println("Nguyễn Quốc Khánh" + "\t" + "24022671" + "\t" + "K69I-IS2" + "\t"
                + "SkyAnzu" + "\t" + "24022671@vnu.edu.vn");
        for (int i = 9; i >= 1; i--) {
            System.out.print(i + " bottle");
            if (i >= 2) {
                System.out.print("s");
            }
            System.out.print(" of beer on the wall, " + i + " bottle");
            if (i >= 2) {
                System.out.print("s");
            }
            System.out.println(" of beer.");
            System.out.println("Take one down, pass it around,");
        }
        System.out.println("No more bottles of beer on the wall.");
    }
}