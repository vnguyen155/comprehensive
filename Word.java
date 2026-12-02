package comprehensive;

import java.lang.Comparable;

public class Word implements Comparable<Word> {
	private String text;
	private String genre;
	private String definition;

	public Word(String text, String genre, String definition) {
		this.text = text;
		this.genre = genre;
		this.definition = definition;
	}

	public String getText() {
		return text;
	}

	public void setText(String newText) {
		this.text = newText;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String newGenre) {
		this.genre = newGenre;
	}

	public String getDefinition() {
		return definition;
	}

	public void setDefinition(String newDefinition) {
		this.definition = newDefinition;
	}

	@Override
	public int compareTo(Word other) {
		if (this.text.compareTo(other.text) > 0) {
			return 1;
		} else if (this.text.compareTo(other.text) < 0) {
			return -1;
		} else {
			if (this.genre.compareTo(other.genre) > 0) {
				return 1;
			} else if (this.genre.compareTo(other.genre) < 0) {
				return -1;
			} else {
				if (this.definition.compareTo(other.definition) > 0) {
					return 1;
				} else if (this.definition.compareTo(other.definition) < 0) {
					return -1;
				} else {
					return 0;
				}
			}
		}
	}

}
