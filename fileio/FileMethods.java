package com.fileio;

import java.io.File;
import java.io.IOException;

public class FileMethods {
public static void main(String[] args) throws IOException {
	File f=new File("D:\\Certificate");
	if(f.createNewFile()) {
		System.out.println("File Created");
	}
	else {
		System.out.println("File Already Exists");
	}
	System.out.println("File Name: "+f.getName());
	System.out.println("Path: "+f.getPath());
	System.out.println("Readable: "+f.canRead());
	System.out.println("Writable: "+f.canWrite());
	System.out.println("File Size: "+f.length());
	
}
}
