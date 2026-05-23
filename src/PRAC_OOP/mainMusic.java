package PRAC_OOP;

import java.util.ArrayList;
import java.util.Random;

class music{
	
	String musicname;
	public music( String musicname) {
		super();
		
		this.musicname = musicname;
	}

	
	public void PlaySong() 
	{
	    
	        System.out.println("Now Playing 🎵: " + musicname);
	    

	}
	
	public String toString()
	{
		return   "  musicname :"+musicname;
	}	
	
}
public class mainMusic {
	public static void main(String[] args) {
		ArrayList<music> m=new  ArrayList<music>();
		m.add(new music("Raja ji baja baje ki nahi baji"));
		m.add(new music("tujhe jo mene dekhna"));
		m.add(new music("tu jo mila"));
		  m.add(new music("tu hai to"));
		for(music mm:m) {
			System.out.println(mm);
		}
		
	     Random r = new Random();
	        int index = r.nextInt(m.size());

	        System.out.println("\n🎶 Random Song:");
	        m.get(index).PlaySong();
		
	}

}
