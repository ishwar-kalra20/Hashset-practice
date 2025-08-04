import java.util.HashSet;

public class Task11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> h = new HashSet<>();
        h.add("Red");
        h.add("White");
        h.add("Black");
        h.add("Green");
        System.out.println(h);
        HashSet<String> h1 = new HashSet<>();
        h1.add("Red");
        h1.add("Pink");
        h1.add("Black");
        h1.add("Orange");
        System.out.println(h1);
        HashSet<String> a = new HashSet<>(h);
        a.retainAll(h1);
        System.out.println("Sample Output:Frist HashSet content: \n"+h);
        System.out.println("Second HashSet content:\n"+h1);
        System.out.println("HashSet content:");
        System.out.println(a);
	}

}
