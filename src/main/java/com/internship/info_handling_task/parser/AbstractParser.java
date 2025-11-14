package com.internship.info_handling_task.parser;

public abstract class AbstractParser implements Parser {
	protected final Parser next;

	protected AbstractParser(Parser next) {
		this.next = next;
	}
}