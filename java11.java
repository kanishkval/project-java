import java.util.Scanner;

public class java11 {
    public static void main(String[] args)
    {
        Scanner st=new Scanner(System.in);
        int row=st.nextInt();
        int col=st.nextInt();
        int arr[][]=new int[row][col];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                arr[i][j]=st.nextInt();
            }
        }
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.println(arr[i][j]+" ");
            }
        }
    }
}
