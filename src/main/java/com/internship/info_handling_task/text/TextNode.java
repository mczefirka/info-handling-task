package com.internship.info_handling_task.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class TextNode implements TextComponent {
	private final ComponentType type;
	private final List<TextComponent> children;

	public TextNode(ComponentType type) {
		this.type = Objects.requireNonNull(type);
		this.children = new ArrayList<>();
	}

	@Override
	public ComponentType getType() {
		return type;
	}

	@Override
	public List<TextComponent> getChildren() {
		return Collections.unmodifiableList(children);
	}

	public void setChildren(List<TextComponent> newChildren) {
		children.clear();
		children.addAll(newChildren);
	}

	@Override
	public String getContent() {
		return null;
	}

	@Override
	public void addChild(TextComponent child) {
		children.add(child);
	}

	@Override
	public boolean isLeaf() {
		return false;
	}
}