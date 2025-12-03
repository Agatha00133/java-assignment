import java.util.Scanner;
public class Swaps{

     public static void main (String[]args){  

     Scanner input=new Scanner(System.in);

     System.out.print("enter number1:");
     int number1= input.nextInt();

     System.out.print("enter number2");
     int number2 = input.nextInt();
     
     int tempNumber = number1;
     number1 = number2;
     number2 = tempNumber;
     System.out.println(number1 + number2);
    
      }
}



