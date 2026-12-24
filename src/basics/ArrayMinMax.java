package basics;

public class ArrayMinMax {
    static void main() {
        int []arr=new int[]{1,2,3,4,5};
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;

       for(int a:arr)
       {
           if(a>max)max=a;
           if(a<min)min=a;
       }

        System.out.println("The maximum number is="+max);
        System.out.println("The minimum number is="+min);

    }
}
