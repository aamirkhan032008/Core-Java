package com.fileio;


import java.io.*;

public class FileException {
public static void main(String[] args) {
	File f=new File("abc1.txt");
	try {
		if(!f.exists()) {
			throw new IOException("File does not Exist");
		}
		BufferedReader br=new BufferedReader(new FileReader(f));
		String line;
		System.out.println("Reading File content\n");
		
		while((line=br.readLine())!=null) {
			System.out.println(line);
		}
		br.close();
	}
	catch (IOException e) {
		System.out.println("Error Ocurred: "+ e.getMessage());
	}
	finally {
		System.out.println("\nProgram FInished.");
	}
}
}
