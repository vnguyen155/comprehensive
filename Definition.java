package comprehensive;

/**
 * Represents one meaning of a word: a part of speech and its definition text.
 * 
 * @author Vany Nguyen & Brooke Griffin
 * @version 12-03-2026
 */
public class Definition implements Comparable<Definition> {
	private String partOfSpeech;
	private String definition;

	/**
	 * Constructs a new Definition with the specific part of speech and definition
	 * of a word.
	 * 
	 * @param partOfSpeech - the part of speech for this definition (e.g., noun,
	 *                     verb, adj,..)
	 * @param definition   - the definition of the word
	 */
	public Definition(String partOfSpeech, String definition) {
		this.partOfSpeech = partOfSpeech;
		this.definition = definition;
	}

	/**
	 * Gets the specific part of speech.
	 * 
	 * @return specific part of speech
	 */
	public String getPartOfSpeech() {
		return partOfSpeech;
	}

	/**
	 * Gets the specific definition of the word.
	 * 
	 * @return specific definition for the word text
	 */
	public String getDefinition() {
		return definition;
	}

	/**
	 * Compares this definition to another, first by part of speech and then, if the
	 * parts of speech are equal, by definition text (both lexicographically).
	 *
	 * @param other - the definition to compare to
	 * @return a negative number if this definition comes first, 0 if they are
	 *         equal, or a positive number if this definition comes after
	 */
	@Override
	public int compareTo(Definition other) {
		int result = this.partOfSpeech.compareTo(other.partOfSpeech);
		if (result != 0) {
			return result;
		}
		return this.definition.compareTo(other.definition);
	}

	/**
	 * Gets this definition formatted as part of speech, period, tab, definition.
	 *
	 * @return the formatted definition, e.g., "noun.\tA tree ..."
	 */
	@Override
	public String toString() {
		return partOfSpeech + ".\t" + definition;
	}
}
