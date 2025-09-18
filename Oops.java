

class pen{
    String color="blue";
    String type="ball";
    void write(){
        System.out.println("Wrinting something");
    }
    void printcolor(){
        System.out.println(this.color);
    }
}
public class Oops{
    public static void main(String[] args){
        pen p1=new pen();
        //p1.color="blue";
        //p1.type="ball";
        System.out.println(p1.color);
        System.out.println(p1.type);
        p1.write();
        pen p2=new pen();
       // p2.color="black";
       // p2.type="gelpen";

       // p1.printcolor();
       // p2.printcolor();


    }
}