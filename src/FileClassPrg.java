package com.gqt.AdvanceJava.ioprgs;

import java.io.File;
import java.io.IOException;

public class FileClassPrg {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String p1 ="D:\\ioprgms1\\file1.txt";
		File f1 = new File(p1);
		f1.createNewFile();//create the the file specifies in the path
	    System.out.println(f1.exists()); // check if the file in the path present or not
	    System.out.println(f1.canExecute());//check if the file have execute right or not
	    System.out.println(f1.canRead());//check if the file have read access
	    System.out.println(f1.canWrite());//check if the file have write access
	    System.out.println(f1.getAbsoluteFile());//display the file path
	    System.out.println(f1.getCanonicalPath());//display the file path
	    System.out.println(f1.getFreeSpace());//display the space unallocated in bytes
	    System.out.println(f1.getName());//display the file name
	    System.out.println(f1.getParent());//display the root path
	    System.out.println(f1.getPath());//display the file path
	    System.out.println(f1.getTotalSpace());//display the space available in bytes
	    System.out.println(f1.getUsableSpace());//display the usable space
	    System.out.println(f1.hashCode());//unique value for the file object
	    System.out.println(f1.isAbsolute());//check if it is an absolute path
	    System.out.println(f1.isHidden());// checks if the path points to hidden file
        File  f2 = new File("D:\\ioprgms1\\hidden.txt");	    
        System.out.println(f2.isHidden());
        System.out.println(f1.lastModified());//last modifies value in terms of long
        System.out.println(f1.length());//prints the no. of characters in the file	    
        File  f3 = new File("D:\\ioprgms1\\File2.txt");
        System.out.println(f1.renameTo(f3));
        System.out.println(f1.exists());
	    System.out.println(f1.isDirectory());//checks if the path points to directory or not
	    System.out.println(f1.isFile());//check if the path points to file or not
	    
		

	}

}
