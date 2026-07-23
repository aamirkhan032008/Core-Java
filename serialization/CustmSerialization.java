package com.serialization;

import java.io.*;

@SuppressWarnings("serial")
class Account implements Serializable{
	String username="Aamirkhan";
	transient String password="Aamirkhan04";
	transient int pin=1234;
	
	private void writeObject(ObjectOutputStream os)throws Exception {
		os.defaultWriteObject();
		String epassword="123"+password;
		int epin=3333+pin;
		os.writeObject(epassword);
		os.writeInt(epin);
		
	}
	private void readObject(ObjectInputStream is)throws Exception {
		is.defaultReadObject();
		String epassword=(String)is.readObject();
		password=epassword.substring(3);
		int epin=is.readInt();
		pin=epin-3333;
	}
}
public class CustmSerialization {
   public static void main(String[] args) throws Exception {
	Account a1=new Account();
	System.out.println(a1.username+"...."+a1.password+"...."+a1.pin);
	
	FileOutputStream fos = new FileOutputStream("abc2.txt");
	ObjectOutputStream oos = new ObjectOutputStream(fos);
	
	oos.writeObject(a1);
	
	FileInputStream fis = new FileInputStream("abc2.txt");
	ObjectInputStream ois = new ObjectInputStream(fis);
	
	Account a2=(Account)ois.readObject();
	System.out.println(a2.username+"...."+a2.password+"...."+a2.pin);
	
	oos.close();
	ois.close();
}
}
