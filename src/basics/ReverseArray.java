package basics;

import java.util.Arrays;

public class ReverseArray {
    static void reverse(int []arr)
    {
        int low=0;
        int high=arr.length-1;

        while(low<high)
        {
            int temp=arr[high];
            arr[high]=arr[low];
            arr[low]=temp;
            low++;
            high--;
        }
    }
    static void main() {
        int []arr=new int[]{23,24,21,20,29};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
}
