import java.util.Scanner;
public class v1 {
    public static void main(String [] args){
        Scanner input=new Scanner(System.in);
        System.out.println("enter number: ");
        int n=input.nextInt();
        int c=0;
        for(int x=1;x<=n;x++) {
            if (n % x == 0)
                c++;
        }

        if(c==2)
            System.out.print("Yes");
        else if(c!=2)
            System.out.print("NO");
        }

}
