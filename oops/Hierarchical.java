package com.oops;

class Document{
	public void opendocument() {
		System.out.println("Document opened");
	}
}
class WordDocument extends Document{
	public void editdocument() {
		System.out.println("Editing document....");
	}
}
class PdfDocument extends Document{
	public void downloaddocument() {
		System.out.println("My document is download");
	}
}
public class Hierarchical {
public static void main(String[] args) {
	WordDocument wddocument=new WordDocument();
	wddocument.opendocument();
	wddocument.editdocument();
	PdfDocument pdf=new PdfDocument();
	pdf.opendocument();
	pdf.downloaddocument();
}
}
