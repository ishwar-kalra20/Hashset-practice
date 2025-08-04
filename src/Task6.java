import java.util.HashSet;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet h =new HashSet();
		h.add("Red");
		h.add("White");
        h.add("Pink");
        h.add("Yellow");
        h.add("Black");
        h.add("Green");
        System.out.println("Original Hash Set: \n"+h);
        h.clone();
        System.out.println("Cloned Hash Set: \n"+h);
	}
}