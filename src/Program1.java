package com.gqt.AdvanceJava.ioprgs;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Program1 {

	public static void main(String[] args) throws FileNotFoundException,IOException {
		// TODO Auto-generated method stub
		String p1 = "D:\\ioprgms1\\input.txt";
	    String p2 ="D:\\ioprgms1\\output.txt";
		FileInputStream fis = new FileInputStream(p1);
		int temp;
		FileOutputStream fos = new  FileOutputStream(p2);
		while((temp=fis.read())!= -1) {
			fos.write(temp);
		}
		fos.close();
         fis.close();
		

	}

}
