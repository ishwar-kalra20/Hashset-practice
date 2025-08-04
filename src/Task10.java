import java.util.HashSet;

public class Task10{
    public static void main(String[] args) {

        HashSet<String> h = new HashSet<>();
        h.add("Red");
        h.add("Green");
        h.add("Black");
        h.add("White");
        System.out.println(h);
        HashSet<String> h1 = new HashSet<>(h);
        h1.add("Red");
        h1.add("Pink");
        h1.add("Black");
        h1.add("Orange");
        System.out.println(h1);
        System.out.println("\nSample Output:");
        for (String a : h) {
            if (h1.contains(a)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}