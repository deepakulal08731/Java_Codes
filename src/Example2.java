package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;

public class Example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> al =new ArrayList<String>();
		al.add("teju");
		al.add("tuju");
		al.add("maha");
		al.add("partha");
		al.add("jith");
		System.out.println(al);
		System.out.println("______________");
		ArrayList<String> res =new ArrayList<String>();
		for(int i=0;i<al.size();i++) {
			res.add(al.get(i).toUpperCase());
		}
		System.out.println(res);
		
	}

}
