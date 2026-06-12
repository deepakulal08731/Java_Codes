package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.Collections;

public class Example4 {

	public static void main(String[] args) {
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
        Collections.sort(al);
        System.out.println(al);
	}

}
