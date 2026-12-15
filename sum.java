import java.util.Scanner;
public class sum{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("please enter the values of num1 and num2:");
        // int num=input.nextInt();//
        // String name=input.next();//
        // System.out.println("name is "+name);//
        Float a =input.nextFloat();
        Float b= input.nextFloat();
        Float sum=a+b;
        System.out.println(sum);

    }
}