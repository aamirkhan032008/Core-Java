package com.fileio;

import java.io.*;

public class FileExtraction {
public static void main(String[] args) throws IOException {
	PrintWriter pw=new PrintWriter("abc2.txt");
	BufferedReader br1=new BufferedReader(new FileReader("abc.txt"));
	String line=br1.readLine();
	while(line !=null) {
		boolean available=false;
		BufferedReader br2=new BufferedReader(new FileReader("abc1.txt"));
		String target=br2.readLine();
		while(target !=null) {
			if(line.equals(target)) {
				available=true;
				break;
			}
			target=br2.readLine();
		}
		if(available==false) {
			pw.println(line);
		}
		line=br1.readLine();
		br2.close();
	}
	pw.flush();
	pw.close();
	br1.close();
}
}
