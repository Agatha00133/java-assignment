import java.util.Random;
public class Taskone{
    public static void main(String[]  args){
    Random input = new Random();
    int number1 =0;
    for (int counter=1;counter <=10;counter ++){
    number1 = input.nextInt(10);
    
    System.out.println(number1);
    }
    }
}
