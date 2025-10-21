package toys;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileSeperators {

	static void dump(String filename) {
		File fl = new File(filename);
		System.out.println(fl.getPath());
		
		try(BufferedReader br = new BufferedReader(new FileReader(fl))) {
			while (true) {
				String line = br.readLine();
				if (line == null) {
					break;					}
				System.out.println(filename + ": "+line);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			
	}
	
	public static void main(String[] args) {
		dump("foo/bar.txt");
		dump("foo\\bar.txt");
		dump("C:\\temp\\t.txt");
		dump("C:/temp/t.txt");
	}

}

