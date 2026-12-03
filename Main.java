package comprehensive;

import java.util.Scanner;
import java.io.File;

public class Main {
	public static void main(String[] args) {
		Glossary glossary = new Glossary(new File(args[0]));
		String menu = "Main menu\n" + "1.  Get metadata\n" + "2.  Get words in range\n" + "3.  Get word\n"
				+ "4.  Get first word\n" + "5.  Get last word\n" + "6.  Get parts of speech\n"
				+ "7.  Update definition\n" + "8.  Delete definition\n" + "9.  Add new definition\n"
				+ "10.  Save dictionary\n" + "11.  Quit\n" + "\n" + "Select an option";

		String userChoice;

		do {
			userChoice = getConsoleInput(menu);
			switch (userChoice) {
			case "1":
				glossary.getMetadata();
				break;

			case "2":
				String startWord = getConsoleInput("Starting word");
				String endWord = getConsoleInput("Ending word");
				glossary.getWordsInRange(startWord, endWord);
				break;

			case "3":
				String option = getConsoleInput("Select a word");
				glossary.getWord(option);
				break;

			case "4":
				glossary.getFirstWord();
				break;

			case "5":
				glossary.getLastWord();
				break;

			case "6":
				String selected = getConsoleInput("Select a word");
				glossary.getWord(selected);
				glossary.getPartsOfSpeech();
				break;

			case "7":
				glossary.updateDefinition();
				break;

			case "8":
				glossary.deleteDefintion();
				break;

			case "9":
				glossary.addNewDefintion();
				break;

			case "10":
				glossary.saveDictionary();
				break;

			case "11":
				break;

			default:
				System.out.println("Invalid input.");
			}
		} while (!userChoice.equals("11"));
	}

	@SuppressWarnings("resource")
	private static String getConsoleInput(String prompt) {
		System.out.print(prompt + ": ");
		return new Scanner(System.in).nextLine();
	}
}
