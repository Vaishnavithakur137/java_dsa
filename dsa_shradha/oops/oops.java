package oops;

class pen {
    String color;
    String type ; // ballpoint or gel
    public void write(){
        System.out.println("write");
    }

    public void printColor(){
        System.out.println(this.color);
    }
}
public class oops {
    public static void main(String arg[]){
        pen pen1 = new pen();
        pen1.color = "blue";
        pen1.type = "gel";
        pen1.write();
        pen1.printColor();
    }
}
