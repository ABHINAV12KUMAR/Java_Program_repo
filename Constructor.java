
// default constuctor : default constructor is created by compiler when the fails to create a constructor

class demo{
    int val=10;
    void test(){
        System.out.println("Execuating test()...");
    }
}
public class Constructor{
    public static void main(String[] args){
      demo d1=new demo();
      System.out.println(d1.val);
      d1.test();
    } 
}

