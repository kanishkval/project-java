import java.util.Scanner;
public class java5{
    public static void main(String[] args) {
        Scanner st=new Scanner(System.in);
        System.out.println("Enter number of units");
        int a=st.nextInt();
        double bill=0;
        if(a<=100)
        {
            bill=a*2.5;
        }
        else if(a<=300)
        {
            bill=(100*2.5)+((a-100)*4.0);
        }
        else
        {
            bill=(100*2.5)+(200*4.0)+((a-300)*6.5);
        }
        bill+=50;
        if(bill>500)
        {
            bill=bill+(bill*0.25);
        }
        System.out.print(bill);
    }
}