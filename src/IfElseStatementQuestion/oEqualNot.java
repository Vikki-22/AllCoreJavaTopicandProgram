package IfElseStatementQuestion;
// check given two no is equal or not
import java.util.*;
public class  oEqualNot {
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.err.println("enter the value of a");
        int a=sc.nextInt();
          System.err.println("enter the value of b");
        int b=sc.nextInt();

    if(a==b){
        System.out.println(" a and b is are equal value");
    }
    else{
        System.out.println("this two no are is not equal");
    }
    }
}