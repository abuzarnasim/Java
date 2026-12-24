package basics;

public class CountEven {
    static int countEven(int []arr)
    {
        int count=0;

        for(int a:arr)
        {
            if(a%2==0)
                count++;
        }
        return count;
    }

    static void main() {
        int []arr=new int[]{1,2,3,4,5};
        System.out.println("The total even numbers in an array is="+countEven(arr));
    }
}
