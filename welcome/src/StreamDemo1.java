import java.util.*;
import java.util.stream.Stream;
//import java.util.stream.*;

public class StreamDemo1 {
	public static void main(String args[]) {
		List <String> list1 = List.of("Apple", "Mango", "Orange");
		for (int i=0; i<list1.size(); i++)
			System.out.println(list1.get(i));
//		Enhanced for loop in java 5
		for (String s : list1)
			System.out.println(s);
		
// Each
	for	list1.forEach(s -> System.out.println(s));
		
//Method Reference
		list1.forEach(System.out::println);
		
//	Creating stream using List
		Stream<String> stream1 = list1.stream();
		stream1.forEach(System.out::println);
		
//	Creating Stream set
		Set<String> set1 = new HashSet<String>(list1);
		Stream<String> stream2 = set1.stream();
		stream2.forEach(System.out::println);
	}

}
