import java.util.Scanner;
public class even{
    public static void main(String[] args){
        
        Scanner input=new Scanner(System.in);
        System.out.println("please enter a number:");
        int num=input.nextInt();
        if (num%2==0){
            System.out.println("the given number is even number");
        }
        else{
            System.out.println("the given number is odd number");
        }
    }
}