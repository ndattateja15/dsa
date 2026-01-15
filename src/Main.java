import sorting.BubbleSort;
import sorting.SelectionSort;

import java.util.Arrays;

class Main{

    public static void main(String[] args){

        int[] nums = new int[]{7,5,6,3,2,1,10,12};
        BubbleSort.bubbleSort(nums);
        System.out.println(Arrays.toString(nums));

    }

}