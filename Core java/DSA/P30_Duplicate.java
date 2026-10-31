import java.util.Scanner;

public class P30_Duplicate {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        StringBuilder input = new StringBuilder(sc.nextLine());
        StringBuilder value = input;
        
        for(int i=0; i<value.length(); i++)
        {
            for(int j=i+1; j<value.length(); j++)
            {
                if(value.charAt(i) == value.charAt(j))
                {
                    value.deleteCharAt(j);
                    j--;
                }
            }
        }
        System.out.println(value);
    }
}
