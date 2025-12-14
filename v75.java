public class v7 {
    public static void main(String[] args) {

        for (int y = 1; y <= 7; y++) {
            int q = 0;
            for (int x = 1; x <= 7; x++) {
                q = x * y;
                long s = 0;
                int p = 1;
                while (q > 0) {
                    s = s + (q % 8) * p;
                    p = p * 10;
                    q = q / 8;
                }
                System.out.println(s);

            }
        }
    }
}
