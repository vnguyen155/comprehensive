package comprehensive;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;

/**
 * Runs the console-based glossary application. Reads the glossary file given as
 * the first command-line argument, then shows the main menu until the user
 * quits. This class only handles console input and output; the glossary
 * operations are done by the Glossary class.
 *
 * @author Vany Nguyen & Brooke Griffin
 * @version 12-03-2026
 */
public class Main {
	/**
	 * Starts the application.
	 *
	 * @param args - the command-line arguments; args[0] is the glossary file path
	 *             and name
	 */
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
				System.out.println();
				glossary.getMetadata();
				break;

			case "2":
				String startWord = getConsoleInput("Starting word");
				String endWord = getConsoleInput("Ending word");
				System.out.println();
				glossary.getWordsInRange(startWord, endWord);
				break;

			case "3":
				String option3 = getConsoleInput("Select a word");
				System.out.println();
				glossary.getWord(option3);
				break;

			case "4":
				System.out.println();
				glossary.getFirstWord();
				break;

			case "5":
				System.out.println();
				glossary.getLastWord();
				break;

			case "6":
				String option6 = getConsoleInput("Select a word");
				System.out.println();
				glossary.getPartsOfSpeech(option6);
				break;

			case "7": {
				String option7 = getConsoleInput("Select a word");
				Word word7 = glossary.findWord(option7);

				// If the word does not exist, prints the word "not found"
				if (word7 == null) {
					System.out.println("\n" + option7 + " not found\n");
					break;
				}

				// Keeps showing the definitions and asking until the user picks a valid number
				while (true) {
					System.out.println("\n" + word7.getNumberedList());
					String input = getConsoleInput("Select a definition to update");

					// Turns the String input into an integer; letters become -1 (invalid)
					int choice;
					try {
						choice = Integer.parseInt(input);
					} catch (NumberFormatException e) {
						choice = -1;
					}

					int count = word7.getNumberOfDefinitions();

					// If the user picks the last number, goes back to the main menu
					if (choice == count + 1) {
						System.out.println();
						break;
					}

					// If the number is not in the list, prints "Invalid selection" and asks again
					if (choice < 1 || choice > count) {
						System.out.println("Invalid selection\n");
						continue;
					}

					// Valid choice -> Updates the given definition (user counts from 1, list counts
					// from 0)
					String newDefinition = getConsoleInput("Type a new definition");
					glossary.updateDefinition(choice - 1, option7, newDefinition);
					System.out.println("\nDefinition updated\n");
					break;
				}
				break;
			}

			case "8": {
				String option8 = getConsoleInput("Select a word");
				Word word8 = glossary.findWord(option8);

				// If the word does not exist, prints the word "not found"
				if (word8 == null) {
					System.out.println("\n" + option8 + " not found\n");
					break;
				}

				// Keeps showing the definitions and asking until the user picks a valid number
				while (true) {
					System.out.println("\n" + word8.getNumberedList());
					String input = getConsoleInput("Select a definition to remove");

					// Turns the String input into an integer; letters become -1 (invalid)
					int choice;
					try {
						choice = Integer.parseInt(input);
					} catch (NumberFormatException e) {
						choice = -1;
					}

					int count = word8.getNumberOfDefinitions();

					// If the user picks the last number, goes back to the main menu
					if (choice == count + 1) {
						System.out.println();
						break;
					}

					// If the number is not in the list, prints "Invalid selection" and asks again
					if (choice < 1 || choice > count) {
						System.out.println("Invalid selection\n");
						continue;
					}

					// Valid choice -> Removes the selected definition; if the word has none left,
					// it is removed too
					boolean wordRemoved = glossary.deleteDefinition(choice - 1, option8);
					System.out.println("\nDefinition removed");
					if (wordRemoved) {
						System.out.println(option8 + " removed");
					}
					System.out.println();
					break;
				}
				break;
			}
			case "9": {
				String word9 = getConsoleInput("Type a word");
				System.out.println("Valid parts of speech [noun, verb, adj, adv, pron, prep, conj, interj]");
				// Keeps asking until the user types a valid part of speech
				String partOfSpeech9 = getConsoleInput("Type a valid part of speech");
				while (!isValidPartOfSpeech(partOfSpeech9)) {
					partOfSpeech9 = getConsoleInput("Type a valid part of speech");
				}

				// Adds the definition to the glossary (creates the word if it is new)
				String definition9 = getConsoleInput("Type a definition");
				glossary.addNewDefinition(word9, partOfSpeech9, definition9);
				System.out.println("\nSuccessfully added!\n");
				break;
			}

			case "10":
				String filePath = getConsoleInput("Type a filename with path");

				// Saves the glossary; if the path is invalid, prints "File not found"
				try {
					glossary.saveDictionary(filePath);
					System.out.println("\nSuccessfully saved dictionary to " + filePath + "\n");
				} catch (IOException e) {
					System.out.println("\nFile not found\n");
				}

				break;

			case "11":
				break;

			// Any other input is not a menu option
			default:
				System.out.println("\nInvalid selection\n\n");
			}
		} while (!userChoice.equals("11"));

	}

	/**
	 * Checks if the given part of speech is one of the valid ones. (option 9)
	 *
	 * @param partOfSpeech - the given part of speech
	 * @return true if it is valid, false otherwise
	 */
	private static boolean isValidPartOfSpeech(String partOfSpeech) {
		String[] validPoS = { "noun", "verb", "adj", "adv", "pron", "prep", "conj", "interj" };
		for (String pos : validPoS) {
			// Returns true as soon as one matches
			if (pos.equals(partOfSpeech)) {
				return true;
			}
		}
		// None matched
		return false;
	}

	/**
	 * Prints the given prompt (followed by ": ") and returns the line the user
	 * types. A new, short-lived Scanner is used each time, as required.
	 *
	 * @param prompt - the given prompt text
	 * @return the console input
	 */
	@SuppressWarnings("resource")
	private static String getConsoleInput(String prompt) {
		System.out.print(prompt + ": ");
		return new Scanner(System.in).nextLine();
	}
}
