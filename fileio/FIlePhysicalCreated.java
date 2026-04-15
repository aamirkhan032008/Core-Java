package com.fileio;

import java.io.File;
import java.io.IOException;

public class FIlePhysicalCreated {
public static void main(String[] args) throws IOException {
	File f=new File("abc2.txt");
	System.out.println(f.exists());
	f.createNewFile();
	System.out.println(f.exists());
}
}