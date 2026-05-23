package StringProgram;
public class MathTest {
    public static void main(String[] args) {
        
      
       System.out.println("-----------OTP GENERATOR----------");
       String otp="";
       for(int i=1;i<=6;i++)
       {
            otp=otp+((int)(Math.random()*10));
       }
       System.out.println("otp="+otp);
    }
}
