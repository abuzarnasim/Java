package basics;

public class ReverseString {
    static String reverseString(char []str)
    {
        int low=0,high=str.length-1;

        while(low<high)
        {
            char temp=str[low];
            str[low]=str[high];
            str[high]=temp;
            low++;
            high--;
        }

        return String.valueOf(str);
    }
    static void main() {
        StringBuilder str=new StringBuilder("Abuzar");
        System.out.println(str.reverse());
        System.out.println(reverseString("Nasim".toCharArray()));
    }
}
