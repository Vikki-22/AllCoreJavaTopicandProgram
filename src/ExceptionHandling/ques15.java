package ExceptionHandling;

public class ques15 {
    public static void main(String[] args) {
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("Null error handled");
            System.out.println(e);
        }
    }
}
