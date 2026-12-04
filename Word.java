package comprehensive;

import java.util.ArrayList;
import java.util.TreeSet;

/**
 * Represents a word and all of its definitions.
 * 
 * @author Vany Nguyen & Brooke Griffin
 * @version 12-03-2026
 */
public class Word {
	private String text;
	private ArrayList<Definition> definitions;

	/**
	 * Constructs a word with the given word text and an empty list of definitions.
	 *
	 * @param text - the given word text
	 */
	public Word(String text) {
		this.text = text;
		this.definitions = new ArrayList<Definition>();
	}

	/**
	 * Gets the word text.
	 * 
	 * @return the word text
	 */
	public String getText() {
		return text;
	}

	/**
	 * Gets the definitions of this word.
	 *
	 * @return the list of definitions
	 */
	public ArrayList<Definition> getDefinitions() {
		return this.definitions;
	}

	/**
	 * Gets the number of definitions of this word.
	 * 
	 * @return the number of definitions
	 */
	public int getNumberOfDefinitions() {
		return this.definitions.size();
	}

	/**
	 * Adds a new definition with the given part of speech to this word. The list is
	 * not sorted here, so sortDefinitions() should be called afterward.
	 *
	 * @param partOfSpeech - the given part of speech (e.g., noun, verb, adj,..)
	 * @param definition   - the given definition text
	 */
	public void addDefinition(String partOfSpeech, String definition) {
		Definition d = new Definition(partOfSpeech, definition);
		this.definitions.add(d);
	}

	/**
	 * Replaces the definition text at the given index, keeping its part of speech,
	 * then re-sorts the definitions.
	 *
	 * @param index         - the given index (0-based)
	 * @param newDefinition - the given new definition text
	 */
	public void updateNewDefinition(int index, String newDefinition) {
		String partOfSpeech = this.definitions.get(index).getPartOfSpeech();
		this.definitions.set(index, new Definition(partOfSpeech, newDefinition));
		sortDefinitions();
	}

	/**
	 * Removes the definition at the specified position.
	 * 
	 * @param index - the given index (0-based)
	 * @return the removed definition
	 */
	public Definition removeDefinition(int index) {
		return this.definitions.remove(index);
	}

	/**
	 * Gets all parts of speech used by this word, without duplicates, in
	 * lexicographic order.
	 *
	 * @return the set of parts of speech for this word
	 */
	public TreeSet<String> getAllPartsOfSpeech() {
		// TreeSet removes duplicates and keeps the parts of speech sorted
		TreeSet<String> partsOfSpeech = new TreeSet<String>();
		for (Definition d : this.definitions) {
			partsOfSpeech.add(d.getPartOfSpeech());
		}
		return partsOfSpeech;
	}

	/**
	 * Sorts the definitions of this word by part of speech, then by definition text
	 * (both lexicographically).
	 */
	public void sortDefinitions() {
		// null means use the compareTo method of Definition
		this.definitions.sort(null);
	}

	/**
	 * Gets this word's definitions as a numbered list, followed by a final "Back to
	 * main menu" option, as shown when updating or deleting. (This is used for
	 * option 7 and 8)
	 *
	 * @return the numbered list of definitions
	 */
	public String getNumberedList() {
		String output = "Definitions for " + this.text + "\n";
		int number = 1;
		for (Definition d : this.definitions) {
			output += number + ". " + d.toString() + "\n";
			number++;
		}
		output += number + ". Back to main menu\n";
		return output;
	}

	/**
	 * Gets the word text followed by each definition on its own line, formatted as
	 * shown in sample run.
	 *
	 * @return the formatted word and its definitions
	 */
	@Override
	public String toString() {
		String textOutput = this.text + "\n";
		for (Definition d : this.definitions) {
			textOutput += "\t" + d.toString() + "\n";
		}
		return textOutput;
	}
}
