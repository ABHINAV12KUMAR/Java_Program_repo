// Bubble sort


class Sorting{
    public static void printarray(int arr[]){
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr={34,45,26,46,38};
        
        // time complexity=0(n^2);
        // bubble sort 
        for (int i=0;i<arr.length;i++){
            int temp=0;
            for (int j=0;j<arr.length-1;j++){
                if (arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        printarray(arr); 
    }
}