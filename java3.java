import java.util.Scanner;

public class java3 {
    public static void main(String[]args)
    {
        Scanner c1=new Scanner(System.in);
        System.out.println("Enter a number");
        int a=c1.nextInt();
        if(a%2==0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
        c1.close();
    }
}
