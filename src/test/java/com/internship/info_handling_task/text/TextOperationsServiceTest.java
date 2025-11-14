package com.internship.info_handling_task.text;

import com.internship.info_handling_task.parser.LexemeParser;
import com.internship.info_handling_task.parser.ParagraphParser;
import com.internship.info_handling_task.parser.SentenceParser;
import com.internship.info_handling_task.parser.TextParser;
import com.internship.info_handling_task.service.TextComposer;
import com.internship.info_handling_task.service.TextOperationsService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class TextOperationsServiceTest {
	private TextOperationsService service;
	private TextComposer composer;
	private TextParser rootParser;

	@BeforeEach
	void setUp() {
		composer = new TextComposer();
		service = new TextOperationsService(composer);
		LexemeParser lexeme = new LexemeParser();
		SentenceParser sentence = new SentenceParser(lexeme);
		ParagraphParser paragraph = new ParagraphParser(sentence);
		rootParser = new TextParser(paragraph);
	}

	@Test
	void maxSentenceCountWithSameWord_simple() {
		String text = "a b c. a d. e a.";
		TextComponent model = rootParser.parse(text);
		int max = service.maxSentenceCountWithSameWord(model);
		Assertions.assertEquals(3, max);
	}

	@Test
	void sentencesSortedByLexemeCount_ordering() {
		String text = "one two. three. zero one two three.";
		TextComponent model = rootParser.parse(text);
		List<String> sorted = service.sentencesSortedByLexemeCount(model);
		Assertions.assertEquals(3, sorted.size());
		Assertions.assertEquals("three.", sorted.get(0));
		Assertions.assertEquals("one two.", sorted.get(1));
		Assertions.assertEquals("zero one two three.", sorted.get(2));
	}

	@Test
	void swapFirstAndLastLexemePreserveLength_equalLengths() {
		String text = "Hello, world.";
		TextComponent model = rootParser.parse(text);
		String result = service.swapFirstAndLastLexemePreserveLength(model);
		Assertions.assertEquals(text.length(), result.length());
		Assertions.assertEquals("world. Hello,", result);
	}
}


