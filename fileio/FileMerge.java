package com.fileio;

import java.io.*;

public class FileMerge {
@SuppressWarnings("resource")
public static void main(String[] args) throws IOException{
	PrintWriter pw=new PrintWriter("abc2.txt");
	BufferedReader br=new BufferedReader(new FileReader("abc.txt"));
	String line=br.readLine();
	while(line!=null) {
		pw.println(line);
		line=br.readLine();
	}
	
	br=new BufferedReader(new FileReader("abc1.txt"));
	line=br.readLine();
	while(line !=null) {
		pw.println(line);
		line=br.readLine();
	}
	pw.flush();
	br.close();
	pw.close();
 }
}
