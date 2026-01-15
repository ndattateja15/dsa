package sorting;

public class BubbleSort {

    public static void bubbleSort(int[] nums){
        for(int i = nums.length-1;i>=0;i--){
            for(int j = 0;j<=i-1;j++){
                if(nums[j] > nums[j+1]){
                    swap(nums,j,j+1);
                }
            }
        }
    }

    public static void swap(int[] nums,int index1, int index2){
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }

}
