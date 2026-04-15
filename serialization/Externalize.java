package com.serialization;

import java.io.*;

public class Externalize implements Externalizable{
	String s;
	int i;
	int j;
	public Externalize() {
		System.out.println("public no-arg constructor");
	}
	public Externalize(String s, int i,int j) {
		this.s=s;
		this.i=i;
		this.j=j;
	}
	public void writeExternal(ObjectOutput out)throws IOException {
		out.writeObject(s);
		out.writeInt(i);
	}
	public void readExternal(ObjectInput in)throws IOException,ClassNotFoundException{
		s=(String)in.readObject();
		i=in.readInt();
	}
	public static void main(String[] args) throws Exception {
		Externalize ext =new Externalize("Aamir",10,20);
		
		FileOutputStream fos=new FileOutputStream("abc2.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(ext);
		
		FileInputStream fis=new FileInputStream("abc2.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Externalize ext2=(Externalize)ois.readObject();
		System.out.println(ext2.s+"..."+ext2.i+"..."+ext2.j);
		
		oos.close();
		ois.close();
	}
}
