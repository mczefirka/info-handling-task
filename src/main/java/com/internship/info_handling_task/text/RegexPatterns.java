package com.internship.info_handling_task.text;

public final class RegexPatterns {
	public static final String PARAGRAPH_SPLIT = "(?:\\r?\\n){2,}";
	public static final String SENTENCE_SPLIT = "(?<=[.!?])\\s+";
	public static final String LEXEME_SPLIT = "\\s+";
	public static final String WORD_TOKEN = "[A-Za-z]+(?:['-][A-Za-z]+)*";
	public static final String PUNCTUATION_TOKEN = "[^A-Za-z\\d\\s]+";

	private RegexPatterns() {
	}
}