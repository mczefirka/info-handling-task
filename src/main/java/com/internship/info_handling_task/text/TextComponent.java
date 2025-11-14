package com.internship.info_handling_task.text;

import java.util.List;

public interface TextComponent {
	ComponentType getType();
	List<TextComponent> getChildren();
	String getContent();
	void addChild(TextComponent child);
	boolean isLeaf();
}