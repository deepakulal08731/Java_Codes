package com.gqt.AdvanceJava.ioprgs;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DeleteFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			String p1 ="D:\\ioprgms1\\file1.txt";
			File f1 = new File(p1);
			if(f1.exists()) {
				f1.delete();
			}else {
				System.out.println("file does not exist");
			}
			
       
	}

}
