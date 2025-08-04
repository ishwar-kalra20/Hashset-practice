import java.util.HashSet;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet h =new HashSet();
		h.add("Red");
		h.add("White");
        h.add("Pink");
        h.add("Yellow");
        h.add("Black");
        h.add("Green");
        System.out.println("Sample Output:Original Hash Set:\n"+h);
        System.out.println("Checking the above array list is empty or not!"+h.isEmpty());
        System.out.println("Remove all the elements from a Hash Set:");
        h.removeAll(h);
        System.out.println("Hash Set after removing all the elements"+h);
	}

}
