package ExceptionProgram;

public class throesExample {

    void age(int n) {
        if (n < 18) {
            throw new ArithmeticException("not eligible");
        } else {
            System.out.println("eligible");
        }
    }

    public static void main(String[] args) {
    	System.out.println("hello");

        try {
            throesExample sc = new throesExample();
            sc.age(25);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}