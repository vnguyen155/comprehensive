package comprehensive;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeMap;

/**
 * Stores a glossary of words, each with one or more definitions, and performs
 * the operations for each menu option. Words are kept in a TreeMap so they stay
 * in lexicographic order (for first word, last word, and words in range).
 *
 * @author Vany Nguyen & Brooke Griffin
 * @version 12-03-2026
 */
public class Glossary {
	private TreeMap<String, Word> words;
	private HashMap<String, Integer> partOfSpeechAmount;
	private int numberOfDefinitions;

	/**
	 * Constructs an empty glossary.
	 */
	public Glossary() {
		this.words = new TreeMap<String, Word>();
		this.partOfSpeechAmount = new HashMap<String, Integer>();
		this.numberOfDefinitions = 0;
	}

	/**
	 * Constructs a glossary by reading every entry from the given file. Each line
	 * has the format "word::partOfSpeech::definition". Entries for the same word
	 * are grouped into one Word, and each word's definitions are sorted after the
	 * whole file is read.
	 *
	 * @param fileName - the given glossary file
	 */
	public Glossary(File fileName) {
		this.words = new TreeMap<String, Word>();
		this.partOfSpeechAmount = new HashMap<String, Integer>();
		this.numberOfDefinitions = 0;

		// The reader is closed automatically when the try block ends
		try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
			String line = in.readLine();

			// Reads each line of the file
			while (line != null) {
				String[] parts = line.split("::", 3);

				// Skips lines that do not have all 3 parts (e.g., an empty last line)
				if (parts.length == 3) {
					// If the word does not exist yet, creates it and puts it in the glossary
					Word word = this.words.get(parts[0]);
					if (word == null) {
						word = new Word(parts[0]);
						this.words.put(parts[0], word);
					}
					word.addDefinition(parts[1], parts[2]);

					// Updates the counters used by option 1
					this.partOfSpeechAmount.put(parts[1], this.partOfSpeechAmount.getOrDefault(parts[1], 0) + 1);
					this.numberOfDefinitions++;
				}
				line = in.readLine();
			}

			// Sorts every word's definitions by part of speech, then definition
			for (Word w : this.words.values()) {
				w.sortDefinitions();
			}
		} catch (IOException e) {
			System.out.println("File not found");
		}
	}

	/**
	 * Option 1: Reports these statistics for the glossary: the total number of
	 * words, the total number of definitions, the average number of definitions per
	 * word (with three digits to the right of the decimal point), the number of
	 * parts of speech used, the first word (if ordered lexicographically), the last
	 * word (if ordered lexicographically) — in that order, one statistic per line.
	 */
	public void getMetadata() {
		// If the glossary is empty, the average is 0 and there is no first or last word
		// (firstKey() and lastKey() would throw an exception, and 0 / 0 is not a
		// number)
		double average = 0;
		String firstWord = "";
		String lastWord = "";
		if (!this.words.isEmpty()) {
			average = (double) this.numberOfDefinitions / this.words.size();
			firstWord = this.words.firstKey();
			lastWord = this.words.lastKey();
		}

		System.out.println("words " + this.words.size());
		System.out.println("definitions " + this.numberOfDefinitions);
		System.out.println("definitions per word " + String.format("%.3f", average));
		System.out.println("parts of speech " + this.partOfSpeechAmount.size());
		System.out.println("first word " + firstWord);
		System.out.println("last word " + lastWord);
		System.out.println();
	}

	/**
	 * Option 2: Gets the ordered list of words between a given starting word and a
	 * given ending word (inclusive), if ordered lexicographically.
	 * 
	 * @param startWord - the given starting word
	 * @param endWord   - the given ending word (inclusive)
	 */
	public void getWordsInRange(String startWord, String endWord) {
		System.out.println("The words between " + startWord + " and " + endWord + " are");

		// If the starting word comes after the ending word, subMap would throw an
		// exception, so no words are printed
		if (startWord.compareTo(endWord) <= 0) {
			Set<String> range = this.words.subMap(startWord, true, endWord, true).keySet();
			for (String str : range) {
				System.out.println("\t" + str);
			}
		}
		System.out.println();
	}

	/**
	 * Option 3: Gets all entries for a given word, showing each definition and
	 * corresponding part of speech.
	 * 
	 * @param wordText - the given word
	 */
	public void getWord(String wordText) {
		Word word = this.words.get(wordText);

		// If the word does not exist, prints the word "not found"
		if (word == null) {
			System.out.println(wordText + " not found\n");
		} else {
			System.out.println(word);
		}
	}

	/**
	 * Option 4: Gets all entries for the first word (if ordered lexicographically).
	 */
	public void getFirstWord() {
		// If the glossary is empty, firstKey() would throw an exception
		if (this.words.isEmpty()) {
			System.out.println("The glossary is empty\n");
			return;
		}
		String firstWord = this.words.firstKey();
		Word first = this.words.get(firstWord);
		System.out.println(first);
	}

	/**
	 * Option 5: Gets all entries for the last word (if ordered lexicographically).
	 */
	public void getLastWord() {
		// If the glossary is empty, lastKey() would throw an exception
		if (this.words.isEmpty()) {
			System.out.println("The glossary is empty\n");
			return;
		}
		String lastWord = this.words.lastKey();
		Word last = this.words.get(lastWord);
		System.out.println(last);
	}

	/**
	 * Option 6: Gets all parts of speech for a given word.
	 * 
	 * @param selectedWord - the given word
	 */
	public void getPartsOfSpeech(String selectedWord) {
		Word word = this.words.get(selectedWord);
		if (word != null) {
			System.out.println(selectedWord);
			// Each part of speech is printed once, in lexicographic order
			for (String pos : word.getAllPartsOfSpeech()) {
				System.out.println("\t" + pos);
			}
		} else {
			System.out.println(selectedWord + " not found");
		}
		System.out.println();
	}

	/**
	 * Option 7: Updates a definition for a given word, selecting from all
	 * definitions for the word.
	 * 
	 * @param index         - the given index of the definition (0-based)
	 * @param selectedWord  - the given word text
	 * @param newDefinition - the given new definition text
	 */
	public void updateDefinition(int index, String selectedWord, String newDefinition) {
		Word word = this.words.get(selectedWord);
		word.updateNewDefinition(index, newDefinition);
	}

	/**
	 * Option 8: Deletes a definition for a given word, selecting from all
	 * definitions for the word. If the deletion results in no definitions for a
	 * word, it is deleted from the glossary.
	 * 
	 * @param index    - the given index of the definition (0-based)
	 * @param selected - the given word text
	 * @return true if the whole word was removed, false otherwise
	 */
	public boolean deleteDefinition(int index, String selected) {
		Word word = this.words.get(selected);
		Definition removed = word.removeDefinition(index);

		// Updates the counters used by option 1
		this.numberOfDefinitions--;
		String pos = removed.getPartOfSpeech();
		int count = this.partOfSpeechAmount.get(pos);
		if (count == 1) {
			this.partOfSpeechAmount.remove(pos);
		} else {
			this.partOfSpeechAmount.put(pos, count - 1);
		}

		// If the word has no definitions left, removes it from the glossary
		if (word.getNumberOfDefinitions() == 0) {
			this.words.remove(selected);
			return true;
		}
		return false;

	}

	/**
	 * Option 9: Adds a new definition for a given word. If the word is not in the
	 * glossary yet, it is added as a new word.
	 * 
	 * @param text         - the given word text
	 * @param partOfSpeech - the given part of speech
	 * @param definition   - the given definition text
	 */
	public void addNewDefinition(String text, String partOfSpeech, String definition) {
		// If the word does not exist yet, creates it and puts it in the glossary
		Word word = this.words.get(text);
		if (word == null) {
			word = new Word(text);
			this.words.put(text, word);
		}

		// Adds the definition, then sorts so the order stays correct
		word.addDefinition(partOfSpeech, definition);
		word.sortDefinitions();

		// Updates the counters used by option 1
		this.numberOfDefinitions++;
		this.partOfSpeechAmount.put(partOfSpeech, this.partOfSpeechAmount.getOrDefault(partOfSpeech, 0) + 1);
	}

	/**
	 * Option 10: Saves the glossary (with any updates) to file, the file path and
	 * name of which is given by the user.
	 * 
	 * @param filePath - the given file path and name
	 * @throws IOException if the file cannot be written (e.g., the folder does not
	 *                     exist)
	 */
	public void saveDictionary(String filePath) throws IOException {
		try (BufferedWriter out = new BufferedWriter(new FileWriter(filePath))) {
			// Writes each definition of each word on its own line
			for (Word w : this.words.values()) {
				for (Definition d : w.getDefinitions()) {
					out.write(w.getText() + "::" + d.getPartOfSpeech() + "::" + d.getDefinition());
					out.newLine();
				}
			}
		}
	}

	/**
	 * Finds the Word object for the given word text.
	 *
	 * @param text - the given word text
	 * @return the Word, or null if the word is not in the glossary
	 */
	public Word findWord(String text) {
		return this.words.get(text);
	}

}
