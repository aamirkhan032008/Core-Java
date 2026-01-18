package com.oops;
 class Animal{ // method overriding
	void makesound() {
		System.out.println("Animal make a sound");
	}
}
   class Dog extends Animal{
	@Override
	void makesound() {
		System.out.println("Dog is barking");
	}
}
 class Cat extends Animal{
	 @Override
	 void makesound() {
		 System.out.println("cat is eating");
	 }
 }
public class RuntimePolymorphismExample {
public static void main(String[] args) {
	Animal myanimal;
	myanimal=new Animal();
	myanimal.makesound();
	myanimal=new Dog();
	myanimal.makesound();
	myanimal=new Cat();
	myanimal.makesound();		
}
}
