import java.util.Scanner;

public class java10 {
    public static void main(String[]args)
    {
        Scanner st=new Scanner(System.in);
        System.out.println("enter your name:");
        String b=st.nextLine();
        char[] c=b.toCharArray();
        for(int i=0;i<c.length-1;i++)
        {
            for(int j=i+1;j<c.length;j++)
            {
                if(c[i]>c[j])
                {
                    char temp=c[i];
                    c[i]=c[j];
                    c[j]=temp;
                }
            }
        }
        System.out.println(new String(c));
        for(int i=0;i<c.length-1;i++)
        {
            for(int j=i+1;j<c.length;j++)
            {
                if(c[i]<c[j])
                {
                    char temp=c[i];
                    c[i]=c[j];
                    c[j]=temp;
                }
            }
        }
         System.out.println(new String(c));
    }
}
