package com.oops;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

@SuppressWarnings("serial")
public class Boys implements Serializable {
	int id = 28;
	String name = "Aamir";

	public static void main(String[] args) throws Exception, IOException {
		Boys by = new Boys();
		ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream("data.text"));
		os.writeObject(by);
		os.close();

		System.out.println("Object Serialized successfully!");
		ObjectInputStream os1 = new ObjectInputStream(new FileInputStream("data.text"));
		//Boys by1 = (Boys) os1.readObject();
		System.out.println("Object Derialized successfully!");

		os1.close();
//		  by1.clone();
	}
}
