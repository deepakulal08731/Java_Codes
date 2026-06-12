package com.gqt.AdvanceJava.ioprgs;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileRedingUsingScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String p1 ="D:\\ioprgms1\\file1.txt";
			FileWriter fw = new FileWriter(p1);
			fw.write("hello welcome to gqt");
			fw.close();
			System.out.println("readign data from the file");
			FileReader fr = new FileReader(p1);
			Scanner sc = new Scanner(fr);
			while(sc.hasNext()) {
				String temp = sc.next();
				System.out.println(temp+" ");
			}
			sc.close();
          fr.close();
		}catch(IOException e) {
			e.printStackTrace();
		}

	}

}
