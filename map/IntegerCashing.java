package com.map;
import java.util.*;
public class IntegerCashing {
public static void main(String[] args) {
  IdentityHashMap<Integer, String> m=new IdentityHashMap<>();
  Integer a=100;
  Integer b=100;
  Integer c=200;
  Integer d=400;
  m.put(a, "Khan");
  m.put(b, "Aamir");
  m.put(c, "Altamash");
  m.put(d,"Moiez");
  System.out.println(a==b);
  System.out.println(m);
  System.out.println("IdentityHashMap size: "+m.size());
  System.out.println(System.identityHashCode(m));
}
}
