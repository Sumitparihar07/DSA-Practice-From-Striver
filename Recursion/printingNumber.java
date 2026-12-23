import java.util.*;

public class printingNumber {

    static void printingRverse(int i,int n){
        System.out.println(n+ " ");
        if(n==i) return;

        printingRverse(i, n-1);
    }

    static void Number(int i,int n){
        System.out.print(i+" ");
        if(i==n) return;

        Number(i+1,n);
    } 

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Starting Number:");
        int i=sc.nextInt();

        System.out.println("Enter Ending Number:");
        int n=sc.nextInt();
        // Number(i,n);
        printingRverse(i, n);

        sc.close();
    }
}
