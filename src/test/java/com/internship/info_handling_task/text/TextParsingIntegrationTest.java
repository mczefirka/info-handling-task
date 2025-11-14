package com.internship.info_handling_task.text;

import com.internship.info_handling_task.parser.LexemeParser;
import com.internship.info_handling_task.parser.ParagraphParser;
import com.internship.info_handling_task.parser.SentenceParser;
import com.internship.info_handling_task.parser.TextParser;
import com.internship.info_handling_task.service.TextComposer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TextParsingIntegrationTest {
	@Test
	void parseAndCompose_roundtrip_basic() {
		String input = "It works. Great!\n\nOk.";
		LexemeParser lexeme = new LexemeParser();
		SentenceParser sentence = new SentenceParser(lexeme);
		ParagraphParser paragraph = new ParagraphParser(sentence);
		TextParser root = new TextParser(paragraph);
		TextComponent model = root.parse(input);
		TextComposer composer = new TextComposer();
		String composed = composer.compose(model);
		Assertions.assertEquals("It works. Great!\n\nOk.", composed);
	}
}


