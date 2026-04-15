package com.String;

public class CountVowelCons {
public static void main(String[] args) {
	String str="hello world";
	int vowel=0,consonent=0;
	for(char c:str.toCharArray()) {
		if(Character.isLetter(c)){
			if("aeiouAEIOU".indexOf(c)!=-1) {
				vowel++;
			}
			else {
				consonent++;
			}
		}
	}
	System.out.println("Vowels: "+vowel);
	System.out.println("Consonenet: "+consonent);
}
}
