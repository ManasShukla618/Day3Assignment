import java.util.*;

public class prime {

    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int a =sc.nextInt();
        for(int i=2;i<=a/2;i++)
        {
            if(a%i==0)
            {
             System.out.println("Number is not prime");
             break;
            }
            else
            {

            
                System.out.println("number is prime");
        }
    }
}
}

    

