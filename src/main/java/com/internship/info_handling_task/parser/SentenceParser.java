package com.internship.info_handling_task.parser;

import com.internship.info_handling_task.text.ComponentType;
import com.internship.info_handling_task.text.RegexPatterns;
import com.internship.info_handling_task.text.TextComponent;
import com.internship.info_handling_task.text.TextNode;
import java.util.regex.Pattern;

public class SentenceParser extends AbstractParser {
	private static final Pattern LEXEME_SPLITTER = Pattern.compile(RegexPatterns.LEXEME_SPLIT);

	public SentenceParser(Parser next) {
		super(next);
	}

	@Override
	public TextComponent parse(String input) {
		String[] parts = LEXEME_SPLITTER.split(input.trim());
		TextNode node = new TextNode(ComponentType.SENTENCE);
		if (parts.length == 0 && !input.isEmpty()) {
			node.addChild(next.parse(input));
			return node;
		}
		for (String l : parts) {
			String trimmed = l.trim();
			if (!trimmed.isEmpty()) {
				node.addChild(next.parse(trimmed));
			}
		}
		return node;
	}
}