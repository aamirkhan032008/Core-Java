package com.fileio;

import java.io.*;

public class FileWriterMthod {
public static void main(String[] args) throws IOException {
	FileWriter fw= new FileWriter("abc.txt");
	fw.write(65);
	fw.write("amir\nSoftwareDeveloper");
	fw.write("\n");
	char[] ch1= {'a','b','c'};
	fw.write(ch1);
	fw.write("\n");
	fw.flush();
	fw.close();
}
}
