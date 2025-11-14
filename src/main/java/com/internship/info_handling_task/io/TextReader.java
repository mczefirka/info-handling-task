package com.internship.info_handling_task.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class TextReader {
	private static final Logger log = LogManager.getLogger(TextReader.class);

	public String readFromFile(Path path) {
		try {
			return Files.readString(path, StandardCharsets.UTF_8);
		} catch (IOException e) {
			log.error("Read error", e);
			throw new IllegalStateException("Cannot read file: " + path);
		}
	}

	public String readFromClasspath(String resourcePath) {
		try {
			ClassPathResource r = new ClassPathResource(resourcePath);
			byte[] bytes = r.getContentAsByteArray();
			return new String(bytes, StandardCharsets.UTF_8);
		} catch (IOException e) {
			log.error("Classpath read error", e);
			throw new IllegalStateException("Cannot read classpath resource: " + resourcePath);
		}
	}
}