import java.util.Scanner;
class student{
    int age;
    String name;
    void display1(int a1){
        if(a1>18)
        {
            System.out.println("valid");
        }
        else{
            System.out.println("Not Valid");
        }
    }
}
public class java4 {
    public static void main(String[]args){
        Scanner c11=new Scanner(System.in);
        student c1=new student();
        int a=input.nextInt();
        c1.age=a;
        c1.name="ram";
        c1.display1(a);
    }
}
