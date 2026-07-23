package com.oops;
abstract class File{
	abstract void writefile();
	public void readfile() {
		System.out.println("file readed Succecfully...");
	}
}
class FileHandler extends File{
	public void writefile() {
		System.out.println("File written Successfully....");
	}
}
public class Abstract {
public static void main(String[] args) {
	FileHandler fl=new FileHandler();
	fl.writefile();
	fl.readfile();
}
}
