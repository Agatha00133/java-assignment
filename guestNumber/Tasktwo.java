import java.util.Random;
public class Tasktwo{
    public static void main(String[]  args){
    Random randon = new Random();
    for(int counter =1 ;counter <5; counter++){

    int index2 = 0;
    
    index2 = randon.nextInt(5);
    System.out.println(" guest any number");

    int number1 = randon.nextInt(10);

    if(10 == 5)
     System.out.println("correct");
    else{
        System.out.println("wrong guess");
    }


    }  

    }
}
