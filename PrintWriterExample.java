package com.codegnan.IOStream;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class PrintWriterExample {

	public static void main(String[] args) {
	try(PrintWriter out=new PrintWriter("JFS44.txt")){
		out.write(100);
		out.write('a');
		out.write(" Ravi ");
		out.write('a');
		out.write(120);
		out.write(" malli ");
		out.println("Hello this message written to this file");
		out.println("Hello java programmers");
		out.println("java is very easy to make practice");
		System.out.println("Data written to a file successful");
		
	} catch (FileNotFoundException e) {
	
		e.printStackTrace();
	}
	}

}
