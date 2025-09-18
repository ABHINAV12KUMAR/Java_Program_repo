
import java.util.Scanner;

class SwapArr{
    public static int[] takeinput(){
         Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int input[]=new int[n];
        for(int i=0;i<n;i++){
             input[i]=sc.nextInt();
        }
        return input;
    }
    static void printArr(int input[]){
        int n=input.length;
        for(int i=0;i<n;i++){
            System.out.println(input[i]);
        }
    }
    static int[] SwapArr(int input[]){
        int n=input.length;
        for(int i=0;i<n-1;i+=2){
            int temp=input[i];
            input[i]=input[i+1];
            input[i+1]=temp;
        }
        return input;
    }
      //return input;

    public static void main(String[] args) {
        int arr[]=takeinput();
        arr=SwapArr(arr);
        printArr(arr);
        //System.out.println("Swap No:"+swap);
    }
}