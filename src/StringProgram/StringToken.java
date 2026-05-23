package StringProgram;
import java.util.*;

public class StringToken 
{
    public static void main(String[] args) {
        String data=" java is a object orinted programing language, java is high  level programming language, java is the best language which makes your carreer brightness, java is guarntee of your job if you learnt  in bets way only from infoviaan .";
        StringTokenizer stn= new StringTokenizer( data, ",");
        while(stn.hasMoreElements()) {
             System.out.println(stn.nextToken());
        }
    }
    
}
