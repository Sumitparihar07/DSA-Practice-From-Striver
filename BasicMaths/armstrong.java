import java.util.*;

public class armstrong {

    static boolean checkArmstrong(int n){
        boolean isArm=false;
        double sum=0;
        int original=n;
        int digits=0;
        for(int temp=n;temp>0;temp/=10){
            digits++;
        }

        while(n>0){
            int i=n%10;
            sum=sum+Math.pow(i,digits);
            n=n/10;
        }
        if(sum==original) isArm=true;
        return isArm;
    }
    void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to check:");
        int n=sc.nextInt();
        sc.close();
        System.out.println(checkArmstrong(n));

    }
}
