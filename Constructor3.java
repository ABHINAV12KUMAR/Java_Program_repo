// 1> Zero Argument constructor:- The zero Argument constructor created by the programmer.

// 2> The zero Argument constructor we can initized the non static data member in side the constructor body.


class School{
    int student;
    double Avgmarks;
    char grade;

   School(){
      student=500;
      Avgmarks=75;
      grade='b';
    }
}
public class Constructor3{
    public static void main(String[] args) {
        School sch= new School();
        System.out.println(sch.student);
        System.out.println(sch.Avgmarks);
        System.out.println(sch.grade);
        
        
    }
    
}