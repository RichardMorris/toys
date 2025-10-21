package toys;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * My task sent  by my teacher
 * Your task is to create a java program that has a full user interface.
 * This program is to take in either the number of a month, 
 * or the name of a month and then 
 * output its season and its number/ vice versa.
 *
 * You are not to use the calendar function as this is too complicated.
 *
 */
public class Seasons {
	
	
	public int foo(int a) {
		return a*3;
	}
	
	public static void main(String[] args) {

		System.out.println("Please enter the number of the month");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		// Ascii
		//    32  = Space
		//    65 = A
		//    66 = B
		
		try {
			String line = br.readLine();
			System.out.println("You typed "+line);
			String lower = line.toLowerCase();
			
			if(lower.equals("jan") || lower.equals("1")) {
				System.out.println("Winter");
			} else if(lower.equals("feb")) {
				System.out.println("Winter");
			} else if(lower.equals("mar")) {
				System.out.println("Spring");
			}
			else {
				System.out.println("Bad input "+line);
			}
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
