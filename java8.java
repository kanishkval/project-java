import java.util.Scanner;

public class java8 {
    public static void main(String[] args) {
        Scanner st=new Scanner(System.in);
        int[] arr=new int[10];
        int i=0;
        for(i=0;i<10;i++)
        {
            arr[i]=st.nextInt();
        }
        int t=st.nextInt();
        int c=0;
        for(i=0;i<10;i++)
        {
            if(arr[i]==t)
            {
                System.out.println("Found");
                c++;
            }
        }
        if(c==0)
        {
            System.out.println("Not Found");
        }
    }
}
