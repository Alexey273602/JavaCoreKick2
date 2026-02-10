package by.kozhevnikov.task2.service.impl;

import by.kozhevnikov.task2.entity.TextComponent;
import by.kozhevnikov.task2.entity.impl.TextComposite;
import by.kozhevnikov.task2.exception.TextException;
import by.kozhevnikov.task2.reader.impl.TextReaderImpl;
import by.kozhevnikov.task2.service.TextService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TextServiceImplTest {

  private TextService service;
  private String filePath;
  private TextComposite root;

  @BeforeEach
  void setUp() throws Exception {
    service = new TextServiceImpl(new TextReaderImpl());

    URL resource = getClass().getClassLoader().getResource("input.txt");
    if (resource == null) {
      throw new IllegalStateException("File input.txt not found in resources!");
    }

    filePath = java.nio.file.Paths.get(resource.toURI()).toString();
    root = service.parseText(filePath);
  }

  @Test
  void testParseAndRestore() throws TextException {
    String restored = service.restoreText(root);

    assertTrue(restored.contains("It has survived"));
    assertTrue(restored.contains("Bye."));
    System.out.println("=== Restored Text ===");
    System.out.println(restored);
  }

  @Test
  void testTextContainsSentences() {
    List<TextComposite> sentences = service.sortSentencesByLexemeCount(root);

    assertFalse(sentences.isEmpty(), "There should be at least one sentence");
    System.out.println("=== Sentences in text ===");
    sentences.forEach(s -> System.out.println(service.restoreText(s)));
  }

  @Test
  void testNoEmptyText() {
    String restored = service.restoreText(root);

    assertNotNull(restored, "Restored text should not be null");
    assertFalse(restored.isBlank(), "Restored text should not be empty or blank");
  }

  @Test
  void testFindMostCommonWordInSentences() {
    var result = service.findMostCommonWordInSentences(root);

    assertNotNull(result, "Result should not be null");
    assertTrue(result.getValue() > 0, "Word should appear in at least one sentence");

    System.out.println("Most common word across sentences: " + result.getKey()
            + " appears in " + result.getValue() + " sentences.");
  }

  @Test
  void testSortSentencesByLexemeCount() {
    List<TextComposite> sentences = service.sortSentencesByLexemeCount(root);

    assertNotNull(sentences, "Sentences list should not be null");
    assertFalse(sentences.isEmpty(), "Sentences list should not be empty");

    int prevSize = 0;
    for (TextComposite sentence : sentences) {
      int size = sentence.getChildren().size();
      assertTrue(size >= prevSize, "Sentences are not sorted by lexeme count");
      prevSize = size;
    }

    System.out.println("=== Sentences sorted by lexeme count ===");
    sentences.forEach(s -> System.out.println(service.restoreText(s)));
  }

  @Test
  void testSwapFirstLastLexemeInSentences() {
    String originalText = service.restoreText(root);

    Map<TextComposite, Integer> lexemeCounts = new HashMap<>();
    for (TextComponent paragraphComponent : root.getChildren()) {
      if (!(paragraphComponent instanceof TextComposite paragraph)) continue;

      for (TextComponent sentenceComponent : paragraph.getChildren()) {
        if (!(sentenceComponent instanceof TextComposite sentence)) continue;

        lexemeCounts.put(sentence, sentence.getChildren().size());
      }
    }

    service.swapFirstLastLexemeInSentences(root);
    String swappedText = service.restoreText(root);

    assertNotNull(swappedText);
    assertNotEquals(originalText, swappedText, "Text should change after swap");

    for (TextComponent paragraphComponent : root.getChildren()) {
      if (!(paragraphComponent instanceof TextComposite paragraph)) continue;

      for (TextComponent sentenceComponent : paragraph.getChildren()) {
        if (!(sentenceComponent instanceof TextComposite sentence)) continue;

        assertEquals(lexemeCounts.get(sentence).intValue(),
                sentence.getChildren().size(),
                "Lexeme count should remain the same after swap");
      }
    }

    System.out.println("=== Text after swapping first and last lexeme in each sentence ===");
    System.out.println(swappedText);
  }
}
