package filesHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;

public class UseFilesHandling {

	public static void main(String[] args) throws InterruptedException {
		String fileName = "javaCreateAndWriteFiles.txt";
		javaCreateAndWriteFiles(fileName);
		javaReadFiles(fileName);
		
		
	}

	public static void javaReadFiles(String fileName) {
		File myFile = new File(fileName);
		try {
			Scanner sc = new Scanner(myFile);

			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}

			sc.close();
		} catch (FileNotFoundException e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}

	}

	// Create and Write files W3school
	public static void javaCreateAndWriteFiles(String fileName) {
		File myFile = new File(fileName);

		try {
			if (myFile.createNewFile()) {
				System.out.println("File created" + myFile.getName());
			} else {
				System.out.println("File already exists.");
			}
		} catch (IOException e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}

		try {
			FileWriter fw = new FileWriter(myFile);
			fw.write("The file name is  " + ": " + myFile.getName());
			fw.close();
			System.out.println("Finished writing in file");
		} catch (IOException e) {
			System.out.println("An error has occured");
			e.printStackTrace();
		}

		// myFile.deleteOnExit();
	}

	// First part of learning with the files
	public static void javaFiles() throws InterruptedException {
		File myFile = new File("Test.txt");

		try {
			myFile.createNewFile();
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println(myFile.getAbsolutePath());

		System.out.println(myFile.exists());

		Thread.sleep(10000);
		myFile.deleteOnExit();
		System.out.println(myFile.getAbsolutePath());
	}
}
