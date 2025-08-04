import java.util.HashSet;
import java.util.TreeSet;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet <String>h =new HashSet();
		h.add("Red");
		h.add("White");
        h.add("Pink");
        h.add("Yellow");
        h.add("Black");
        h.add("Green");
        System.out.println("Original Hash Set: \n"+h);
     
        TreeSet<String> tr= new TreeSet<>(h);
        System.out.println("TreeSet elements :");
        for (String a : tr) {
            System.out.println(a);
        }
	}
}