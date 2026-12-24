import java.util.*;

public class sumByRecursion {

    static int Byn(int n){
        if(n==0) return 0;
        return n+Byn(n-1);
    }

    static void numberSum(int i,long sum){
        if(i<1){
            System.out.println(sum);
            return;
        }

        numberSum(i-1,sum+i);
    }

    public static void main(){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the Range of Number:");
        int range=sc.nextInt();
       // numberSum(range,0);
       System.out.println(Byn(range));

        sc.close();
    }
    
}
