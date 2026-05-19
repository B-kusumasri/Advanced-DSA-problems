import java.util.*;
class CutTheString 
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int i=1,j=s.length()-2;
        int c1=1,c2=1;
        while(i<=j)
        {
            if(s.charAt(i)!=s.charAt(i-1))
            c1++;
            if(s.charAt(j)!=s.charAt(j+1))
            c2++;
            i++;
            j--;
        }
        System.out.println("after cutting "+Math.min(c1,c2));
    }
}