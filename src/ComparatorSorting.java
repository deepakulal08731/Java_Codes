package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ComparatorSorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> al =new ArrayList<String>();
		al.add("virat");
		al.add("dhoni");
		al.add("maha");
		al.add("partha");
		al.add("jith");
		   System.out.println(al);
	        System.out.println("___________");
	        
	   List<String> list = al.stream().sorted((s1,s2)->s1.compareTo(s2)).collect(Collectors.toList());
	   System.out.println(list);

	}

}
