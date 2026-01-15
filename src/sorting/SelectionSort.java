package sorting;

public class SelectionSort {

    public static void selectionSort(int[] nums){
        for(int i = 0;i<nums.length;i++){
            for(int j = 0;j<nums.length;j++){
                if(nums[j]>nums[i]){
                    swap(nums,i,j);
                }
            }
        }
    }

    public static void swap(int[] nums, int index1, int index2){
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }

}
