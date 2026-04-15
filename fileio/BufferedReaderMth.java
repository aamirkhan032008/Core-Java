package com.fileio;

import java.io.*;

public class BufferedReaderMth {
public static void main(String[] args)throws IOException {
   FileWriter fw=new FileWriter("abc.txt");
   BufferedWriter bw=new BufferedWriter(fw);
   bw.write(65);
   bw.newLine();
   char[] ch= {'a','b','c'};
   bw.write(ch);
   bw.newLine();
   bw.write("Aamir khan");
   bw.newLine();
   bw.write("SoftWare Developer");
   bw.flush();
   bw.close();
   System.out.println("Wite SuccessFully");
}
}
