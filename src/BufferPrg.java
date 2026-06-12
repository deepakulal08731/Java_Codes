package com.gqt.AdvanceJava.ioprgs;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferPrg {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String p1 = "D:\\ioprgms1\\in1.txt";
	    String p2 ="D:\\ioprgms1\\out1.txt";
		FileReader fr = new FileReader(p1);
		BufferedReader br = new  BufferedReader(fr);
		int temp;
		FileWriter fw = new  FileWriter(p2);
		BufferedWriter bw = new BufferedWriter(fw);
		while((temp=br.read())!= -1) {
			bw.write(temp);
		}
		br.close();
        bw.close();
		fr.close();
         fw.close();
		

	}

}
