package com.fileio;

import java.io.File;

public class FileListMeth {
public static void main(String[] args) {
	int count=0;
	File f=new File("D:\\Certificate");
	String [] s=f.list();
	for(String s1: s) {
		count++;
		System.out.println(s1);
	}
	System.out.println("Total Number: "+ count);
}
}
