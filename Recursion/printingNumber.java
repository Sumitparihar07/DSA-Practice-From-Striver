import java.util.*;

public class printingNumber {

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
        Number(i,n);

        sc.close();
    }
}
