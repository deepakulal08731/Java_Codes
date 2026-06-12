package com.gqt.AdvanceJava.ioprgs;

import java.awt.List;
import java.util.ArrayList;



public class CountMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> al =new ArrayList<String>();
		al.add("virat");
		al.add("dhoni");
		al.add("maha");
		al.add("partha");
		al.add("jith");
		System.out.println(al);
		System.out.println("______________");
		long count = al.stream().filter(s-> s.length()==5).count();
		System.out.println(count);

	}

}
