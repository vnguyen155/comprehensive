package comprehensive;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		String read = "";
		try {
			BufferedReader in = new BufferedReader(new FileReader(args[0]));
			String line = in.readLine();
			while (line != null) {
				read = read + line + "\n";
				line = in.readLine();
			}
			System.out.println(read);
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
		} catch (IOException e) {
			e.printStackTrace();
		}

		String menu = "Main menu\n" + "1.  Get metadata\n" + "2.  Get words in range\n" + "3.  Get word\n"
				+ "4.  Get first word\n" + "5.  Get last word\n" + "6.  Get parts of speech\n"
				+ "7.  Update definition\n" + "8.  Delete definition\n" + "9.  Add new definition\n"
				+ "10.  Save dictionary\n" + "11.  Quit\n" + "\n" + "Select an option";

		String userChoice;

		do {
			userChoice = getConsoleInput(menu);
			switch (userChoice) {
			case "1":
				System.out.println("Get metadata");
				getMetadata();
				break;

			case "2":
				System.out.println("Get words in range");
				getWordsInRange();
				break;

			case "3":
				System.out.println("Get word");
				getWord();
				break;

			case "4":
				System.out.println("Get first word");
				getFirstWord();
				break;

			case "5":
				System.out.println("Get last word");
				getLastWord();
				break;

			case "6":
				System.out.println("Get parts of speech");
				getPartsOfSpeech();
				break;

			case "7":
				System.out.println("Update definition");
				updateDefinition();
				break;

			case "8":
				System.out.println("Delete definition");
				deleteDefintion();
				break;

			case "9":
				System.out.println("Add new definition");
				addNewDefintion();
				break;

			case "10":
				System.out.println("Save dictionary");
				saveDictionary();
				break;

			case "11":
				break;

			default:
				System.out.println("Invalid input.");
			}
		} while (!userChoice.equals("11"));
	}

	private static void getMetadata() {
		// TODO Auto-generated method stub

	}

	private static void getWordsInRange() {
		// TODO Auto-generated method stub

	}

	private static void getWord() {
		// TODO Auto-generated method stub

	}

	private static void getFirstWord() {
		// TODO Auto-generated method stub

	}

	private static void getLastWord() {
		// TODO Auto-generated method stub

	}

	private static void getPartsOfSpeech() {
		// TODO Auto-generated method stub

	}

	private static void updateDefinition() {
		// TODO Auto-generated method stub

	}

	private static void deleteDefintion() {
		// TODO Auto-generated method stub

	}

	private static void addNewDefintion() {
		// TODO Auto-generated method stub

	}

	private static void saveDictionary() {
		// TODO Auto-generated method stub

	}

	@SuppressWarnings("resource")
	private static String getConsoleInput(String prompt) {
		System.out.print(prompt + ": ");
		return new Scanner(System.in).nextLine();
	}
}
