package hangman;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.io.File;


public class UseHangman {

	static Scanner input;
	private static final int maxWrong_ = 5;
	public static int guess_ = 0;
	public static int wrong_ = 0;

	public static void main(String[] args) throws IOException {
		input = new Scanner(System.in);
		System.out.println("\tWelcome to the HANGMAN Game\t");
		RandomWord();

	}

	public static void RandomWord() throws IOException {
		String[] allwords = importWords();

		Random obj = new Random();
		int randInt = obj.nextInt(allwords.length);

		String randWord = allwords[randInt];
		randWord = randWord.toUpperCase();

		String wordBlank = randWord.replaceAll("[A-Z]", ".");

		System.out.println("The Game is about to start");

		startGame(randWord, wordBlank);
	}

	private static void startGame(String randWord, String wordBlank) {

		String guess; // Store each new guess
		char letter; // Store the guessed letter

		String allGuesses = ""; // All guessed letter stored
		while (wrong_ < maxWrong_ && wordBlank.contains(".")) {
			System.out.println("\nGuess what word this is : " + wordBlank + "\n");

			int temp = maxWrong_ - wrong_;
			System.out.println("You still have " + temp + " guess left");

			// take user input
			System.out.println("-----------------------");
			System.out.println("Type your Guess : ");
			System.out.println("-----------------------\n");
 
			guess = input.nextLine();

			guess = guess.toUpperCase();

			letter = guess.charAt(0); // Take the first value input

			if ((allGuesses.indexOf(letter)) != -1) {
				System.out.println("You already TESTED " + letter + ".");
			} else {// has he already tested this letter

				allGuesses += letter;

				// is the letter in the word?
				if (randWord.indexOf(letter) != -1) {
					System.out.println("You guess a new letter ! " + letter);

					// Find position of letter in randWord and change it in wordBlank
					for (int i = 0; i < randWord.length(); i++) {
						if (randWord.charAt(i) == letter) {
							wordBlank = wordBlank.substring(0, i) + letter + wordBlank.substring(i + 1);
						}
					}

				} else {
					System.out.println("Womp Womp " + letter + " is not in the word");
					wrong_++;
				}

				guess_++;

			}
		}

		if (wrong_ == maxWrong_) {
			System.out.print("You Lost! The correct word was " + randWord);
		}else {
			System.out.println("YOU WON The correct word was " + randWord);
		}
		
	}

	public static String[] importWords() throws IOException {
		String fileName = "C:\\DEV\\Java\\Projet divers\\Hangman\\src\\hangman\\English_Dictionnary.txt";

		List<String> list = new LinkedList<String>();

		File relativeFile = new File(fileName);
		Scanner myReader = new Scanner(relativeFile);
		while (myReader.hasNextLine()) {
			list.add(myReader.nextLine());
		}
		myReader.close();

		return toArray(list);

	}

	public static String[] toArray(List<String> myList) {
		String[] tab = new String[myList.size()];
		int i = 0;
		for (String value : myList) {
			tab[i++] = value;
		}

		return tab;

	}

	public static void printTab(Object[] tab) {
		for (int i = 0; i < tab.length; i++) {
			System.out.println(tab[i]);
		}
	}
	// Scan imput from user

}
