import java.util.*;

public class palindrome {
    static boolean checkPalindrome(int n){
        int original=n;
        int reverse=0;
        boolean b=false;

        while(n>0){
            int i=n%10;
            reverse=reverse*10+i;
            n=n/10;
        }

        if(reverse==original) b=true;
        return b;
    }

    void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n=sc.nextInt();
        System.out.println(checkPalindrome(n));
        sc.close();
    }
}
