import java.util.Scanner;
public class greet{
    public static void main(String[] args){
        
        Scanner input=new Scanner(System.in);
        System.out.println("please enter your name:");
        String name=input.nextLine();
        System.out.println("Hi! Good morning welcome to our house" +  name);

    }
}