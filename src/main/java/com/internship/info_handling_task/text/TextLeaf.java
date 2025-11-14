package com.internship.info_handling_task.text;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class TextLeaf implements TextComponent {
	private final ComponentType type;
	private final String content;

	public TextLeaf(ComponentType type, String content) {
		this.type = Objects.requireNonNull(type);
		this.content = Objects.requireNonNull(content);
	}

	@Override
	public ComponentType getType() {
		return type;
	}

	@Override
	public List<TextComponent> getChildren() {
		return Collections.emptyList();
	}

	@Override
	public String getContent() {
		return content;
	}

	@Override
	public void addChild(TextComponent child) {
		throw new UnsupportedOperationException("Leaf");
	}

	@Override
	public boolean isLeaf() {
		return true;
	}
}