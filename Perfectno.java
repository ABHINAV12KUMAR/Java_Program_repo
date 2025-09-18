class Perfectno{
    public static void main(String[] args) {
        int nums=153;
        int a=1;
        int sum=0;
        while(a<=nums/2){
              if(nums%a==0){
              sum=sum+a;
               }
              a++;
        }
        System.out.print(sum+" ");
        if(nums==sum){
            System.out.println("perfect no");
        }
        else {
            System.out.println("Not perfect no");
        }
    }

}