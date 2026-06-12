package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;

public class MinMaxMethod {

	public static void main(String[] args) {
		ArrayList<String> al =new ArrayList<String>();
		al.add("virat");
		al.add("dhoni");
		al.add("maha");
		al.add("partha");
		al.add("jith");
		System.out.println(al);
		System.out.println("________________");
		String min = al.stream().min((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("the minmun valued string "+min);
		System.out.println("_____________");
		String max = al.stream().max((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("the max values string "+max);

	}

}
