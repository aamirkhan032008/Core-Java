package com.String;

public final class CustomImmutable {
  private int i;
  CustomImmutable(int i) {
	this.i=i;
}
  public CustomImmutable modify(int i) {
	  
	  if(this.i==i) {
		  return this;
	  }
	  else {
		return new CustomImmutable(i);
	}
  }
  public static void main(String[] args) {
	  CustomImmutable ci1=new CustomImmutable(25);
	  CustomImmutable ci2=ci1.modify(28);
	  CustomImmutable ci3=ci1.modify(25);
	  
	  System.out.println(ci1==ci2);
	  System.out.println(ci1==ci3);
}
}
