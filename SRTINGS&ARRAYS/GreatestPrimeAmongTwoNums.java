import java.util.*;
class GreatestPrimeAmongTwoNums
 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        while(!isprime(n1))
        {
            n1--;
        }
        while(!isprime(n2))
        {
            n2--;
        }
        System.out.println("after cutting "+(n1-n2));
    }
    static boolean isprime(int n)
    {
        if(n==1)
        return false;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
                if(n%i==0)
                return false;
        }
        return true;
     }
}