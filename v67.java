import java.util.Scanner;
public class v6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int k=0;
        int n1=0;
        for(int x=1;x<=100;x++) {
            System.out.println("enter number: ");
            int n = input.nextInt();
            n1 = n;
            int p = 0;
            while (n > 0) {
                p = p * 10 + (n % 10);
                n = n / 10;
                if (n1 == p)
                    k++;
            }
        }
        System.out.println("k="+k);







    }
}