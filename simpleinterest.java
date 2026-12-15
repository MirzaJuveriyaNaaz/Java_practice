import java.util.Scanner;
public class simpleinterest{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("**simple interest calculator:");
        System.out.println("please enter the values for p,r,t:");
        Float P=input.nextFloat();
        Float R=input.nextFloat();
        Float T=input.nextFloat();
        double formula=(P*R*T)/100;
        System.out.println(formula);
    }
    }
