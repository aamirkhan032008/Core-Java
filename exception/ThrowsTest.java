package com.exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

class ReatandWrite{
	 void readfile() throws FileNotFoundException {
		 @SuppressWarnings({ "unused", "resource" })
		 FileInputStream fl=new FileInputStream("d:/abc.text");
		 
	}
	 void writefile() throws FileNotFoundException {
		 @SuppressWarnings("unused")
		 String ts="this is a test";
		 @SuppressWarnings({ "unused", "resource" })
		 FileOutputStream op=new FileOutputStream("d:/xyz.text");
	  }
	}
public class ThrowsTest {
public static void main(String[] args)  {
	ReatandWrite rw=new ReatandWrite();
	try {
	rw.readfile();
	}
	catch(FileNotFoundException e) {
		e.printStackTrace();
	System.out.println("hiii..");

}
}
}