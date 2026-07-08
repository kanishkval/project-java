import java.util.Scanner;

public class java6 {
    public static void main(String[]args)
    {
        Scanner v=new Scanner(System.in);
        System.out.println("Enter Tamil Mark");
        int t=v.nextInt();
        System.out.println("Enter English Mark");
        int e=v.nextInt();
        System.out.println("Enter Maths Mark");
        int m=v.nextInt();
        System.out.println("Enter Physics Mark");
        int c=v.nextInt();
        System.out.println("Enter Chemistry Mark");
        int ch=v.nextInt();
        System.out.println("Enter Computer Mark");
        int co=v.nextInt();
        int total=t+e+m+c+ch+co;
        char g;
        double g1=total/6.0;
        if(g1>=90)
        {
            g='A';
        }
        else if(g1>=80 && g1<=89)
        {
            g='B';
        }
        else if(g1>=70 && g1<=79)
        {
            g='C';
        }
        else if(g1>=60 && g1<=69)
        {
            g='D';
        }
        else if(g1>=50 && g1<=59)
        {
            g='E';
        }
        else
        {
            g='F';
        }
        System.out.println(total);
        System.out.println(g1);
        System.out.println(g);
    }
}
