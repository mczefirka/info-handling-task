package com.internship.info_handling_task.parser;

import com.internship.info_handling_task.text.ComponentType;
import com.internship.info_handling_task.text.RegexPatterns;
import com.internship.info_handling_task.text.TextComponent;
import com.internship.info_handling_task.text.TextNode;
import java.util.regex.Pattern;

public class ParagraphParser extends AbstractParser {
	private static final Pattern SENTENCE_SPLITTER = Pattern.compile(RegexPatterns.SENTENCE_SPLIT);

	public ParagraphParser(Parser next) {
		super(next);
	}

	@Override
	public TextComponent parse(String input) {
		String[] parts = SENTENCE_SPLITTER.split(input.trim());
		TextNode node = new TextNode(ComponentType.PARAGRAPH);
		if (parts.length == 0 && !input.isEmpty()) {
			node.addChild(next.parse(input));
			return node;
		}
		for (String s : parts) {
			String trimmed = s.trim();
			if (!trimmed.isEmpty()) {
				node.addChild(next.parse(trimmed));
			}
		}
		return node;
	}
}