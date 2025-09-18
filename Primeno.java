class Primeno
{
    public static void main(String[] args) {
        int n =5;
      boolean isprime=true;
      if (n<2){
          isprime =false;
      }
      else {
        for(int i=2;i<n;i++){
            if(n%i==0){
                isprime =false;
                break;
            }
        }
        String result=isprime?"true":"false";
        System.out.println(result);
      }
    }
}