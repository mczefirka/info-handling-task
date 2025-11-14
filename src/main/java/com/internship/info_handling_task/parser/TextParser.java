package com.internship.info_handling_task.parser;

import com.internship.info_handling_task.text.ComponentType;
import com.internship.info_handling_task.text.RegexPatterns;
import com.internship.info_handling_task.text.TextComponent;
import com.internship.info_handling_task.text.TextNode;
import java.util.regex.Pattern;

public class TextParser extends AbstractParser {
	private static final Pattern PARAGRAPH_SPLITTER = Pattern.compile(RegexPatterns.PARAGRAPH_SPLIT);

	public TextParser(Parser next) {
		super(next);
	}

	@Override
	public TextComponent parse(String input) {
		String normalized = input.replace("\r\n", "\n").replace("\r", "\n");
		String[] parts = PARAGRAPH_SPLITTER.split(normalized);
		TextNode node = new TextNode(ComponentType.TEXT);
		if (parts.length == 0 && !normalized.isEmpty()) {
			node.addChild(next.parse(normalized));
			return node;
		}
		for (String p : parts) {
			String trimmed = p.trim();
			if (!trimmed.isEmpty()) {
				node.addChild(next.parse(trimmed));
			}
		}
		return node;
	}
}