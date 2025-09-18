class fal{
       static boolean two_three(int nums){
        if( nums > 9 && nums < 100){
            return true;
        } else {
            return false;
        }
        
    }
    
    public static void main(String[] args) {
        
    int abc = 12;
    System.out.println(two_three(abc));
}
}