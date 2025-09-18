

class Sorting2{
    public static void printArray(int Nums[]){
        for (int i=0;i<Nums.length;i++){
            System.out.println(Nums[i]);
        }
    }
    public static void main(String[] args){
        int[] Nums={23,12,34,45,9,25};
        for (int i=0;i<Nums.length-1;i++){
            int smallest=i;
            int temp=0;
            for (int j=i+1;j<Nums.length;j++){
                if (Nums[smallest]>Nums[j]){
                    smallest=j;
                }
                
            }
            temp=Nums[smallest];
            Nums[smallest]=Nums[i];
            Nums[i]=temp;
        }
        printArray(Nums);
    } 
}