import java.util.Scanner;
public class v2 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("enter number: ");
        int n=input.nextInt();
        long p=1;
        for(int x=1;x<=n;x++)
            p=p*x;
        System.out.print(p);
    }
}
