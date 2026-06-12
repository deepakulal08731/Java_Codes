package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;

public class Example3 {

	public static void main(String[] args) {
		ArrayList<String> al =new ArrayList<String>();
		al.add("virat");
		al.add("dhoni");
		al.add("maha");
		al.add("partha");
		al.add("jith");
		System.out.println(al);
		System.out.println("______________");
		int count =0;
		for(int i=0;i<al.size();i++) {
			if(al.get(i).length()==5) {
				count++;
			}
		}
         System.out.println(count);
	}

}
