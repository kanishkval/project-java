import java.util.Scanner;

public class java9 {
    public static void main(String[] args) {
        Scanner st=new Scanner(System.in);
        int n=st.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) 
        {
            arr[i]=st.nextInt();
        }
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]>arr[j])
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
