package PRAC_OOP;

public class TrafficLight {
    public String color = "red";
    public int duration = 10;

    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;

        if (this.color.equalsIgnoreCase("red")) {
            System.out.println("Wait! Signal is red..!");
        } else {
            System.out.println("Go! Signal is green..!");
        }
    }

    public void changecolor() {
        if (this.color.equalsIgnoreCase("red")) {
            this.color = "green";
            System.out.println("Signal changed to GREEN → Go!");
        } else {
            this.color = "red";
            System.out.println("Signal changed to RED → Stop!");
        }
    }

   
    public static void main(String[] args) {

        TrafficLight t = new TrafficLight("green", 10);

        t.changecolor(); // red
        t.changecolor(); // green
    }
}