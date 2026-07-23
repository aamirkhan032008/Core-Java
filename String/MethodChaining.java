package com.String;

public class MethodChaining {
public static void main(String[] args) {
	String str="Java";
	String result=str.toUpperCase()
			.concat(" Progrsming")
			.replaceAll("JAVA", "CORE JAVA");
	System.out.println(result);
	
}
}
