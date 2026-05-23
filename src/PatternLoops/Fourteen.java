package PatternLoops;
public class Fourteen
 {
    public static void main(String[] args)
     {
        int no=5;
     for(int i=1;i<=5;i++)   
     { 
        for (int j=i;j>=1;j--)
        {
  System.out.print(" ");
        }
       for(int k=i;k<=5;k++)
       {
        System.err.print(no);
       }
       System.out.println();
       no--;
     }
    }
}
