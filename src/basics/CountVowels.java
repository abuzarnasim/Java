package basics;

public class CountVowels {
    static int countVowels(String str)
    {
        int count=0;

        for(char c:str.toLowerCase().toCharArray())
        {
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
            {
                count ++;
            }
        }
        return count;
    }
    static void main() {
        System.out.println("The number of vowels is="+countVowels("Educataion"));
        System.out.println("The number of vowels is="+countVowels("rhythm"));
    }
}
