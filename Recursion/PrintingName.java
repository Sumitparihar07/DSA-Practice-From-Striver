
public class PrintingName {

    static void Name(int count){
        String name="Sumit";
        
        if(count>5){
            return;
        }
        System.out.println(name);
        

        Name(count+1);
    }
    public static void main(String[] args){

        Name(1);

    }
}
