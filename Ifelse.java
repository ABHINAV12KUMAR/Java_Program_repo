import java.util.Scanner;
class Ifelse{
    public static void main(String[] args) {
        System.out.println("Enter the no");
        Scanner scn=new Scanner(System.in);
        int a=scn.nextInt();

        if (a%2==1){
           System.out.println("Wired");
        }
        else {
            if (a>=2 && a<=5){
                System.out.println("Not wired");
            }
               else if(a>=6 && a<=20){
                System.out.println("Not wired");
               }
               else {
                System.out.println("Wired");
               }
        }
    }
}