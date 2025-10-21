package toys;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class WordLengthSorter {

	public static void main(String[] args) {

		List<String> words = Arrays.asList(
				new String[]{"one","two","three","four","five"});

		words.sort(new Comparator<String>(){
			@Override
			public int compare(String o1, String o2) {
				return Integer.compare(o1.length(),o2.length());
			}});
		
		System.out.println(words);
		
//		Collections.sort(words, (s1,s2) -> Integer.compare(s2.length(),s1.length()) );

//		words.sort((s1,s2) -> Integer.compare(s2.length(),s1.length()) );

		words.sort(Comparator.comparingInt(String::length));

		System.out.println(words);

	}

}
