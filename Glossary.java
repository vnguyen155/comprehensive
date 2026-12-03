package comprehensive;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeMap;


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
	 * Constructs a glossary from a given file.
	 */
	@SuppressWarnings("resource")
	public Glossary(File fileName) {
		this.words = new TreeMap<String, Word>();
		this.partOfSpeechAmount = new HashMap<String, Integer>();
		this.numberOfDefinitions = 0;
		try {
			BufferedReader in = new BufferedReader(new FileReader(fileName));
			String line = in.readLine();

			// Reads each words from the file
			while (line != null) {
				String[] validWord = line.split("::", 3);
				if (this.words.containsKey(validWord[0])) {
					Word existedWord = this.words.get(validWord[0]);
					existedWord.addDefinition(validWord[1], validWord[2]);
				} else {
					Word newWord = new Word(validWord[0]);
					newWord.addDefinition(validWord[1], validWord[2]);
					this.words.put(validWord[0], newWord);
				}
				this.partOfSpeechAmount.get(validWord[1]);
				if (this.partOfSpeechAmount.get(validWord[1]) == null) {
					this.partOfSpeechAmount.put(validWord[1], 1);
				} else {
					int count = this.partOfSpeechAmount.get(validWord[1]);
					this.partOfSpeechAmount.put(validWord[1], count + 1);
				}
				this.numberOfDefinitions++;
				line = in.readLine();
			}

			// Sort every word's definitions by part of speech, then definition
			for (Word w : this.words.values()) {
				w.sortDefinitions();
			}
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Reports these statistics for the glossary: the total number of words, the
	 * total number of definitions, the average number of definitions per word (with
	 * three digits to the right of the decimal point), the number of parts of
	 * speech used, the first word (if ordered lexicographically), the last word (if
	 * ordered lexicographically) — in that order, one statistic per line.
	 */
	public void getMetadata() {
		System.out.print("words " + this.words.size() + "\n" + "definitions " + this.numberOfDefinitions + "\n"
				+ "definitions per word "
				+ (String.format("%.3f", (double) this.numberOfDefinitions / this.words.size())) + "\n"
				+ "parts of speech " + this.partOfSpeechAmount.size() + "\n" + "first word " + this.words.firstKey()
				+ "\n" + "last word " + this.words.lastKey() + "\n\n");
	}

	/**
	 * Gets the ordered list of words between a given starting word and a given
	 * ending word (inclusive), if ordered lexicographically.
	 * 
	 * @param startWord - the given starting word
	 * @param endWord   - the given ending word (inclusive)
	 */
	public void getWordsInRange(String startWord, String endWord) {
		Set<String> range = this.words.subMap(startWord, true, endWord, true).keySet();
		System.out.println("\nThe words between " + startWord + " and " + endWord + " are");
		for (String str : range) {
			System.out.println("\t" + str);
		}
		System.out.println();
	}

	/**
	 * Gets all entries for a given word, showing each definition and corresponding
	 * part of speech.
	 * 
	 * @param wordText - the given word
	 */
	public void getWord(String wordText) {
		if (this.words.containsKey(wordText)) {
			Word text = this.words.get(wordText);
			System.out.println(text);
		} else {
			System.out.println(wordText + " not found");
		}
	}

	/**
	 * Gets all entries for the first word (if ordered lexicographically).
	 */
	public void getFirstWord() {
		String firstWord = this.words.firstKey();
		Word first = this.words.get(firstWord);
		System.out.println(first);
	}

	/**
	 * Gets all entries for the last word (if ordered lexicographically).
	 */
	public void getLastWord() {
		String lastWord = this.words.lastKey();
		Word last = this.words.get(lastWord);
		System.out.println(last);
	}

	/**
	 * Gets all parts of speech for a given word.
	 */
	public void getPartsOfSpeech(String selectedWord) {
		for (Word w : )
	}

	public void updateDefinition() {
		// TODO Auto-generated method stub
		System.out.println("Not yet implemented");
	}

	public void deleteDefintion() {
		// TODO Auto-generated method stub
		System.out.println("Not yet implemented");
	}

	public void addNewDefintion() {
		// TODO Auto-generated method stub
		System.out.println("Not yet implemented");
	}

	public void saveDictionary() {
		// TODO Auto-generated method stub
		System.out.println("Not yet implemented");
	}

}
