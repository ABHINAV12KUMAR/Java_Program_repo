class Methods2{
    static int  primeNo(int a){
        if(a<2){
            isprime=false;
        }
        else{
            for(int i=2;i<n;i++){
                if (a%i==0){
                    isprime=false;
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        boolean isprime ="true";
        //int val=primeNo;
        System.out.println(primeNo(13));
    }
}