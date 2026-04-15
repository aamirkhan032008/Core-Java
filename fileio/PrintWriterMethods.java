package com.fileio;

import java.io.*;

public class PrintWriterMethods {
public static void main(String[] args)throws IOException {
	FileWriter fw=new FileWriter("abc.txt");
	PrintWriter pw=new PrintWriter(fw);
	pw.write(65);
	pw.println(97);
	pw.println('m');
	pw.println("Aamirkhan");
	pw.print(true);
	pw.flush();
	pw.close();
}
}
