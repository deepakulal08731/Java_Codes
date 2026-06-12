package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.Scanner;

public class Example1 {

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
		ArrayList<Integer> res =new ArrayList<Integer>();
		for(int i=0;i<al.size();i++) {
			if(al.get(i)%2==0) {
				res.add(al.get(i));
			}
		}
		System.out.println("resultant array list="+res);
		
		
	}

}
