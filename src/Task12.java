import java.util.HashSet;

public class Task12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> h = new HashSet<>();
        h.add("Red");
        h.add("White");
        h.add("Black");
        h.add("Green");
        System.out.println(h);
        System.out.println("Sample Output:Original hash set contains: \n"+h);
        h.removeAll(h);
        System.out.println("HashSet content:"+h);
	}

}
