package com.gqt.AdvanceJava.ioprgs;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SortMethod1 {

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
        List<Integer> res = al.stream().sorted().collect(Collectors.toList());
        System.out.println(res);

	}

}
