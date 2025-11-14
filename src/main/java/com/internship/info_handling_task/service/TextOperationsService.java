package com.internship.info_handling_task.service;

import com.internship.info_handling_task.parser.LexemeParser;
import com.internship.info_handling_task.text.ComponentType;
import com.internship.info_handling_task.text.TextComponent;
import com.internship.info_handling_task.text.TextNode;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TextOperationsService {
    private final TextComposer composer;

    public TextOperationsService(TextComposer composer) {
        this.composer = composer;
    }

    public int maxSentenceCountWithSameWord(TextComponent text) {
        List<TextComponent> sentences = collectSentences(text);
        Map<String, Integer> wordToSentenceCount = new HashMap<>();
        for (TextComponent sentence : sentences) {
            Set<String> unique = new HashSet<>();
            for (TextComponent lexeme : sentence.getChildren()) {
                for (TextComponent token : lexeme.getChildren()) {
                    if (token.getType() == ComponentType.WORD) {
                        unique.add(token.getContent().toLowerCase());
                    }
                }
            }
            for (String w : unique) {
                wordToSentenceCount.merge(w, 1, Integer::sum);
            }
        }
        return wordToSentenceCount.values().stream().max(Integer::compareTo).orElse(0);
    }

    public List<String> sentencesSortedByLexemeCount(TextComponent text) {
        List<TextComponent> sentences = collectSentences(text);
        return sentences.stream()
                .sorted(Comparator.comparingInt(s -> s.getChildren().size()))
                .map(composer::compose)
                .collect(Collectors.toList());
    }

    public String swapFirstAndLastLexemePreserveLength(TextComponent text) {
        List<TextComponent> sentences = collectSentences(text);
        LexemeParser lexemeParser = new LexemeParser();
        for (TextComponent sentence : sentences) {
            List<TextComponent> lexemes = new ArrayList<>(sentence.getChildren());
            if (lexemes.size() < 2) {
                continue;
            }
            TextComponent first = lexemes.get(0);
            TextComponent last = lexemes.get(lexemes.size() - 1);
            String a = composer.compose(first);
            String b = composer.compose(last);
            int lenA = a.length();
            int lenB = b.length();
            String newA = fitToLength(b, lenA);
            String newB = fitToLength(a, lenB);
            TextComponent newFirst = lexemeParser.parse(newA);
            TextComponent newLast = lexemeParser.parse(newB);
            if (first instanceof TextNode fn) {
                fn.setChildren(newFirst.getChildren());
            }
            if (last instanceof TextNode ln) {
                ln.setChildren(newLast.getChildren());
            }
        }
        return composer.compose(text);
    }

    private String fitToLength(String s, int len) {
        if (s.length() == len) {
            return s;
        }
        if (s.length() > len) {
            return s.substring(0, len);
        }
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < len) {
            sb.append(' ');
        }
        return sb.toString();
    }

    private List<TextComponent> collectSentences(TextComponent text) {
        List<TextComponent> sentences = new ArrayList<>();
        if (text.getType() == ComponentType.TEXT) {
            for (TextComponent p : text.getChildren()) {
                for (TextComponent s : p.getChildren()) {
                    if (s.getType() == ComponentType.SENTENCE) {
                        sentences.add(s);
                    }
                }
            }
        }
        return sentences;
    }
}