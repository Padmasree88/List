package svpcet;
import java.util.*;
import java.util.LinkedHashMap;
import java.util.Map;
public class List1 {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s=new LinkedHashMap<>();
		s.put(598,"sita");
		s.put(576,"riya");
		s.put(577,"priya");
		s.put(599,"padma");
		System.out.println(s.containsKey(577));
		System.out.println(s.containsValue("priya"));
		System.out.println(s.size());
		s.remove(599);
		System.out.println(s);
		System.out.println(s.isEmpty());
		s.clear();
		System.out.println(s);
	}

}
