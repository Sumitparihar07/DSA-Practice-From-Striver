import java.util.*;

public class countDigits{

    static int digits(int n){
        int count=0;
        while(n>0){
            count++;
            n/=10;
        }
        return count;
    }

    static int usingLog(int n){
        int count=(int)Math.log10(n)+1;
        return count;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        sc.close();
        
        System.out.println(digits(n));
        System.out.println(usingLog(n));
    }
}