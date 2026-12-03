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
	 * Constructs an empty list to store the definitions of a given word text.
	 *
	 * @param text - the given word text
	 */
	public Word(String text) {
		this.text = text;
		this.definitions = new ArrayList<Definition>();
	}

	/**
	 * Gets the word text
	 * 
	 * @return the word text
	 */
	public String getText() {
		return text;
	}

	public void addDefinition(String partOfSpeech, String definition) {
		Definition d = new Definition(partOfSpeech, definition);
		this.definitions.add(d);
	}

	public TreeSet<String> addPartsOfSpeech() {
		TreeSet<String> partsOfSpeech = new TreeSet<String>();
		for (Definition d : this.definitions) {
			partsOfSpeech.add(d.getPartOfSpeech());
		}
		return partsOfSpeech;
	}

	public void sortDefinitions() {
		this.definitions.sort(null);
	}

	@Override
	public String toString() {
		String textOutput = this.text + "\n";
		for (Definition d : this.definitions) {
			String partOfSpeech = d.getPartOfSpeech();
			String definition = d.getDefinition();
			textOutput += "\t" + partOfSpeech + ".\t" + definition + "\n";
		}
		return textOutput;
	}
}
