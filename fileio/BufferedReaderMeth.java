package com.fileio;

import java.io.*;

public class BufferedReaderMeth {
public static void main(String[] args) throws IOException {
	FileReader fw=new FileReader("abc.txt");
	BufferedReader br=new BufferedReader(fw);
	String line=br.readLine();
	while(line !=null) {
		System.out.println(line);
		line =br.readLine();
	}
	br.close();
}
}
