package com.gqt.AdvanceJava.ioprgs;


import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProgram2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String p1 = "D:\\ioprgms1\\in.txt";
	    String p2 ="D:\\ioprgms1\\out.txt";
		FileReader fr = new FileReader(p1);
		int temp;
		FileWriter fw = new  FileWriter(p2);
		while((temp=fr.read())!= -1) {
			fw.write(temp);
		}
		fr.close();
         fw.close();
		

	}

}
