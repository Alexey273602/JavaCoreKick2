package by.kozhevnikov.task2.service.impl;

import by.kozhevnikov.task2.entity.TextComponent;
import by.kozhevnikov.task2.entity.TextComponentType;
import by.kozhevnikov.task2.entity.impl.TextComposite;
import by.kozhevnikov.task2.exception.TextException;
import by.kozhevnikov.task2.parser.*;
import by.kozhevnikov.task2.parser.impl.*;
import by.kozhevnikov.task2.reader.TextReader;
import by.kozhevnikov.task2.service.TextService;

import java.util.*;

public class TextServiceImpl implements TextService {

  private final TextReader reader;

  public TextServiceImpl(TextReader reader) {
    this.reader = reader;
  }

  @Override
  public TextComposite parseText(String filePath) throws TextException {
    String rawText = reader.read(filePath);

    TextComposite root = new TextComposite(TextComponentType.TEXT);

    CustomParser textParser = new TextParser();
    CustomParser paragraphParser = new ParagraphParser();
    CustomParser sentenceParser = new SentenceParser();
    CustomParser lexemeParser = new LexemeParser();

    textParser.setNext(paragraphParser);
    paragraphParser.setNext(sentenceParser);
    sentenceParser.setNext(lexemeParser);

    textParser.parse(rawText, root);

    return root;
  }

  @Override
  public String restoreText(TextComposite root) {
    return root.restore();
  }

  @Override
  public Map.Entry<String, Integer> findMostCommonWordInSentences(TextComposite text) {
    Map<String, Set<TextComposite>> wordSentences = new HashMap<>();

    for (TextComponent paragraphComponent : text.getChildren()) {
      if (!(paragraphComponent instanceof TextComposite paragraph)) continue;

      for (TextComponent sentenceComponent : paragraph.getChildren()) {
        if (!(sentenceComponent instanceof TextComposite sentence)) continue;

        Set<String> wordsInSentence = new HashSet<>();
        for (TextComponent lexemeComponent : sentence.getChildren()) {
          if (!(lexemeComponent instanceof TextComposite lexeme)) continue;

          String word = restoreText(lexeme).toLowerCase();
          wordsInSentence.add(word);
        }

        for (String word : wordsInSentence) {
          wordSentences.computeIfAbsent(word, k -> new HashSet<>()).add(sentence);
        }
      }
    }

    return wordSentences.entrySet().stream()
            .max(Comparator.comparingInt(e -> e.getValue().size()))
            .map(e -> Map.entry(e.getKey(), e.getValue().size()))
            .orElse(null);
  }

  @Override
  public List<TextComposite> sortSentencesByLexemeCount(TextComposite text) {
    List<TextComposite> sentences = new ArrayList<>();

    for (TextComponent paragraphComponent : text.getChildren()) {
      if (!(paragraphComponent instanceof TextComposite paragraph)) continue;

      for (TextComponent sentenceComponent : paragraph.getChildren()) {
        if (!(sentenceComponent instanceof TextComposite sentence)) continue;
        sentences.add(sentence);
      }
    }

    sentences.sort(Comparator.comparingInt(s -> s.getChildren().size()));
    return sentences;
  }

  @Override
  public void swapFirstLastLexemeInSentences(TextComposite text) {
    for (TextComponent paragraphComponent : text.getChildren()) {
      if (!(paragraphComponent instanceof TextComposite paragraph)) continue;

      for (TextComponent sentenceComponent : paragraph.getChildren()) {
        if (!(sentenceComponent instanceof TextComposite sentence)) continue;

        List<TextComponent> lexemes = new ArrayList<>(sentence.getChildren());
        if (lexemes.size() <= 1) continue;

        int firstIndex = -1;
        int lastIndex = -1;
        for (int i = 0; i < lexemes.size(); i++) {
          String content = lexemes.get(i).restore();
          if (content.matches("\\w+")) {
            if (firstIndex == -1) firstIndex = i;
            lastIndex = i;
          }
        }

        if (firstIndex != -1 && firstIndex != lastIndex) {
          Collections.swap(lexemes, firstIndex, lastIndex);

          sentence.getChildrenMutable().clear();
          lexemes.forEach(sentence::add);
        }
      }
    }
  }


}
