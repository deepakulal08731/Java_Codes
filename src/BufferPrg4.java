package com.gqt.AdvanceJava.ioprgs;


import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferPrg4 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String p1 = "D:\\ioprgms1\\vid.mp4";
	    String p2 ="D:\\ioprgms1\\vidCopy.mp4";
		FileInputStream fis = new FileInputStream(p1);
		BufferedInputStream bis = new  BufferedInputStream(fis);
		int temp;
		FileOutputStream fos = new  FileOutputStream(p2);
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		while((temp=bis.read())!= -1) {
			bos.write(temp);
		}
		bis.close();
        bos.close();
		fis.close();
         fos.close();
		

	}

}
