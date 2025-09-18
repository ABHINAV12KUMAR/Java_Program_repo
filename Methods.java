class Methods{
    static int isprime(int a){
        
        if (a<2){
            isprime =false ;
        }
        else {
            for(int i=2;i<a;i++){
                if (a%i==0){
                    isprime=false;
                    break;
                }
            }
            
        }
    }
    public static void main(String[] args) {
        boolean isprime=true;
        int a=13;
        System.out.println(isprimen(a));
        String result=isprime?"true":"false";
         return result;
    }
}