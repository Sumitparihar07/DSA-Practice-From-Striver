import java.util.*;

public class gcd {

    static void reverseStart(int a,int b){
        for(int i=Math.min(a,b);i>=1;i--){
            if(a%i==0 && b%i==0){
                System.out.println(i);
                break;
            }
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number:");
        int n=sc.nextInt();
        System.out.println("Enter the second number:");
        int m=sc.nextInt();
        
        int gcd=0;

        for(int i=1;i<=Math.min(n,m);i++){
            if(n%i==0 && m%i==0) gcd=i;
        }
        System.out.println(gcd);

        sc.close();
    }
}
