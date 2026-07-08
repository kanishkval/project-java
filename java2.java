import java.util.Scanner;

public class java2 {
    public static void main(String[]args){
        Scanner c1=new Scanner(System.in);
        System.out.println("enter number");
        int a=c1.nextInt();
        System.out.println("enter number");
        int b=c1.nextInt();
        int sum=a+b;
        int dif=a-b;
        int mul=a*b;
        System.out.println(sum+","+dif+","+mul);
    }
    
}
