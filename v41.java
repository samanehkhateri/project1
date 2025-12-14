public class v3 {
    public static void main(String[] args){
        long a=0;
        long b=1;
        int k=2;
        long c=0;
        System.out.print(a+"-" );
        System.out.print(b+"-" );
        while(k<50){
            c=a+b;
            a=b;
            b=c;
            System.out.print(c+"-" );
            k++;
        }
    }
}
