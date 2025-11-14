package com.internship.info_handling_task.service;

import com.internship.info_handling_task.text.ComponentType;
import com.internship.info_handling_task.text.TextComponent;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TextComposer {
	public String compose(TextComponent component) {
		if (component.isLeaf()) {
			return component.getContent();
		}
		if (component.getType() == ComponentType.TEXT) {
			return join(component.getChildren(), "\n\n");
		}
		if (component.getType() == ComponentType.PARAGRAPH) {
			return join(component.getChildren(), " ");
		}
		if (component.getType() == ComponentType.SENTENCE) {
			return join(component.getChildren(), " ");
		}
		if (component.getType() == ComponentType.LEXEME) {
			return join(component.getChildren(), "");
		}
		return "";
	}

	private String join(List<TextComponent> parts, String delimiter) {
		return parts.stream().map(this::compose).collect(Collectors.joining(delimiter));
	}
}