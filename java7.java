import java.util.Scanner;;
public class java7 {
    public static void main(String[] args) {
        int i;
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        for(i=0;i<5;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(i=0;i<5;i++)
        {
            System.out.println(arr[i]);
        }
        for(i=4;i>=0;i--)
        {
            System.out.println(arr[i]);
        }
    }
}
