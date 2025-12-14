import java.util.Scanner;
public class v4 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("enter number: ");
        int n=input.nextInt();
        int s=1;
        while(n>0) {
            s = s * (n % 10);
            n = n / 10;
        }
        System.out.print("s="+s);


    }
}
