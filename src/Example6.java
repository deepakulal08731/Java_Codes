package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Example6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> al =new ArrayList<String>();
		al.add("virat");
		al.add("dhoni");
		al.add("maha");
		al.add("partha");
		al.add("jith");
		System.out.println(al);
		System.out.println("________________");
		Collections.sort(al);
		System.out.println(al);

	}

}
