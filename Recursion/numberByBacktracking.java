public class numberByBacktracking {

    static void reverseNumber(int i,int n){
        if(i>n) return;
        reverseNumber(i+1,n);

        System.out.println(i);
    }

    static void Number(int i,int n){
        if(i<1) return;
        Number(i-1,n);

        System.out.println(i);
    }

    void main(){
       // Number(6,6);
        reverseNumber(1,6);
    }
    
}
