import java.util.*;

public class prime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean b=true;
        if(n<=2) b=true;
        else{
            for(int i=2;i<n;i++){
                if(n%i==0) b=false;
            }
        }
        
        if(b==true) System.out.println(n +" is prime number");
        else System.out.println(n+" is not a prime Number");

        sc.close();
    }
}
