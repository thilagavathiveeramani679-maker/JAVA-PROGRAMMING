public class nestedforloop {
    public static void main(String[] args) {
        for (int i = 1; i <= 700; i++) {
            for (int j = 1; j <= 1000; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}