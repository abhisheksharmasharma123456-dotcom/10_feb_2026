import java.util.Scanner;
public class CheckNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number");
        int x=sc.nextInt();
        if(x>0)
        {
            System.out.println("This is positive number");
        }
        if(x==0)
        {
            System.out.println("zero");
        }
        if(x<0)
        {
            System.out.println("This is negative number");
        }
    }
    
}
