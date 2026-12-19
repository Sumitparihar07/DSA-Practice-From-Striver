import java.util.*;

public class reverseNumber {
    static int afterCheck(int n){
        int reverse=0;
        
        while(n>0){
            int i=n%10;
            reverse=reverse*10+i;
            n/=10;

        }
        return reverse;
    }

    void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number");
        int n=sc.nextInt();
        System.out.println(afterCheck(n));
        
        sc.close();
    }

}
