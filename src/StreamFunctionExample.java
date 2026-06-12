package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class StreamFunctionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al =new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter ther number of elemets to be added");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			al.add(sc.nextInt());
		}
		System.out.println(al);
		System.out.println("_______________");
		List<Integer> list = al.stream().filter(l -> l%2==0).collect(Collectors.toList());
		System.out.println(list);

	}

}
