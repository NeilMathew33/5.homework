import java.util.Scanner;

public class Main {

    static int findMin(int a, int b)
    {
        if(a<b)
        {
            return a;
        }
        else
        {
            return b;
        }
    }

    public static void main(String[] args)
    {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter first number");
        int num1=scanner.nextInt();

        System.out.println("Enter second number");
        int num2=scanner.nextInt();

        int result=findMin(num1,num2);

        System.out.println(result);
    }

}