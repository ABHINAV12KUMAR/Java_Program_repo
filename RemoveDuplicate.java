// Remove Duplicates from Sorted Array
class RemoveDuplicate{
    static int RemoveDuplicates(int[] nums){
        int i=0;
       for (int j=1;j<nums.length;j++){
        if (nums[i]!=nums[j]){
            nums[i+1]=nums[j];
            i++;
        }
       }
       return i+1;
    }
    public static void main(String[] args) {
        int[] nums={12,23,13,12,23};
        
        //RemoveDuplicate(nums);
           RemoveDuplicates(nums);
             
        for (int i=0;i<nums.length;i++){
        System.out.println(nums[i]);
        }
    }
}