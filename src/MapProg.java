package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MapProg {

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
		List<String> list = al.stream().map(l-> l.toUpperCase()).collect(Collectors.toList());
		System.out.println(list);
		
		

	}

}
