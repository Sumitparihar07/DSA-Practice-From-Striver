public class printName {
    static void Name(int count){
        String name="Sumit";
        if(count==6) return;
        System.out.println(name);

        Name(count+1);

    }

    void main(){
        Name(1);
    }
    
}
