package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;

public class ForeachMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al =new ArrayList<>();
        al.add(400);
        al.add(350);
        al.add(300);
        al.add(250);
        al.add(200);
        al.add(1);
        al.add(375);
        System.out.println(al);
        System.out.println("___________");
        al.stream().forEach(i->System.out.println(i));
        System.out.println("___________");
        al.stream().forEach(System.out::println);

	}

}
