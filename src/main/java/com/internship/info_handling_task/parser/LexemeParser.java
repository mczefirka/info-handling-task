package com.internship.info_handling_task.parser;

import com.internship.info_handling_task.text.ComponentType;
import com.internship.info_handling_task.text.RegexPatterns;
import com.internship.info_handling_task.text.TextComponent;
import com.internship.info_handling_task.text.TextLeaf;
import com.internship.info_handling_task.text.TextNode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LexemeParser extends AbstractParser {
	private static final Pattern TOKENIZER = Pattern.compile("(" + RegexPatterns.WORD_TOKEN + ")|(" + RegexPatterns.PUNCTUATION_TOKEN + ")");

	public LexemeParser() {
		super(null);
	}

	@Override
	public TextComponent parse(String input) {
		TextNode node = new TextNode(ComponentType.LEXEME);
		Matcher m = TOKENIZER.matcher(input);
		while (m.find()) {
			String word = m.group(1);
			String punct = m.group(2);
			if (word != null) {
				node.addChild(new TextLeaf(ComponentType.WORD, word));
			} else if (punct != null) {
				node.addChild(new TextLeaf(ComponentType.PUNCTUATION, punct));
			}
		}
		if (node.getChildren().isEmpty()) {
			node.addChild(new TextLeaf(ComponentType.PUNCTUATION, input));
		}
		return node;
	}
}