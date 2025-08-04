import java.util.HashSet;

public class Task7 {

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
      
        System.out.println("Array elements:  ");
        for (String a : h) {
            System.out.println(a);
        }
	}
}