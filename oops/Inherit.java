package com.oops;

class Media{
	public void play() {
		System.out.println("media plays....");
	}
	public void mediastop() {
		System.out.println("Media Stop...");
	}
}
class Child extends Media{
	public void childmedia() {
		System.out.println("child class of media...");
	}
}
class Video extends Media{
	public void pause() {
		System.out.println("video pause...");
	}
}
class Audio extends Video{
	public void stop() {
		System.out.println("Audio stop...");
	}
}
public class Inherit {
public static void main(String[] args) {
	Audio ad= new Audio();
	Child cl=new Child();
	ad.play();
	ad.pause();
	ad.stop();
	ad.mediastop();
	cl.mediastop();
	cl.childmedia();
}
}