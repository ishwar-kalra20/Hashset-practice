import java.util.ArrayList;
import java.util.HashSet;

public class Task9{
    public static void main(String[] args) {

        System.out.println("Test input:");
        System.out.println("Red, White, Pink, Yellow, Black, Green");
        HashSet<String> h = new HashSet<>();
        h.add("Red");
        h.add("White");
        h.add("Pink");
        h.add("Yellow");
        h.add("Black");
        h.add("Green");
        ArrayList<String> a = new ArrayList<>(h);
        System.out.println("\nSample Output:");
        System.out.println("Original Hash Set: " + h);
        System.out.println("ArrayList contains: " + a);
    }
}
