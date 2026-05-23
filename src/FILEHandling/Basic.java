package FILEHandling;

import java.io.File;
import java.io.IOException;

//import MAP.main;

public class Basic {
	public static void main(String[] args) {
    File f= new File("vikki.txt");
		
		
		if(f.delete()) System.out.println("file deleted successfully");
		else System.out.println("file not exist");
		}
	}

