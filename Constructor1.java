
//parameterized constructor:- The parameterized constructor is created by the programmer;
// *>--- In parameterized constructor we can intilized with help of argument;

class Student{
    String name;
    int rollNumber;

     Student(String name,int rollNumber){
       this.name=name;
       this.rollNumber=rollNumber;
    }

    

}
public class Constructor1{
    public static void main(String[] args){
        Student s1= new Student("Abhinav",105);
        System.out.println(s1.name);
         System.out.println(s1.rollNumber);
        
        

    }
}