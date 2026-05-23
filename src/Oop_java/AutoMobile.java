package Oop_java;

import AllLoops.primeNo;

public class AutoMobile 
{
   private String color;
   private int Speed ;
   private String make;
   public static int No_of_GEAR;
   public String getColor() {
	return color;
   }
   public void setColor(String color) {
	this.color = color;
   }
   public int getSpeed() {
	return Speed;
   }
   public void pressBreak(int speed) {
	Speed -= speed;
   }
   
   public void Accelerator(int speed) {
		Speed += speed;
	   }
  
   public void setMake(String make) {
	this.make = make;
   }
   public String getmake() {
	   return make;
   }
   
   
   
   
   public static int getNo_of_GEAR() {
	return No_of_GEAR;
   }
   public static void changeGear(int no_of_GEAR) {
	No_of_GEAR = no_of_GEAR;
   }
   
}
