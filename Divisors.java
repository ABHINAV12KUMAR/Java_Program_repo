


class Divisors{
    public static void main(String[] args) {
        int nums=12;
        int a=1;
        while(a<=nums/2){
              if(nums%a==0){
               System.out.println(a);
              }
              a++;
        }
    }

}