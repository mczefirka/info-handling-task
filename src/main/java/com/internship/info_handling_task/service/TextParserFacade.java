package com.internship.info_handling_task.service;

import com.internship.info_handling_task.parser.LexemeParser;
import com.internship.info_handling_task.parser.ParagraphParser;
import com.internship.info_handling_task.parser.Parser;
import com.internship.info_handling_task.parser.SentenceParser;
import com.internship.info_handling_task.parser.TextParser;
import com.internship.info_handling_task.text.TextComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class TextParserFacade {
	private static final Logger log = LogManager.getLogger(TextParserFacade.class);
	private final Parser chain;

	public TextParserFacade() {
		LexemeParser lexeme = new LexemeParser();
		SentenceParser sentence = new SentenceParser(lexeme);
		ParagraphParser paragraph = new ParagraphParser(sentence);
		this.chain = new TextParser(paragraph);
	}

	public TextComponent parse(String input) {
		log.debug("Parsing text");
		return chain.parse(input == null ? "" : input);
	}
}