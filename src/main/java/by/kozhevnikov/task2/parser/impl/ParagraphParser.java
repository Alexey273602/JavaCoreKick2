package by.kozhevnikov.task2.parser.impl;

import by.kozhevnikov.task2.entity.TextComponentType;
import by.kozhevnikov.task2.entity.impl.TextComposite;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ParagraphParser extends AbstractParser {

  private static final Pattern PARAGRAPH_PATTERN =
          Pattern.compile("(.+?)(\\r?\\n|$)", Pattern.DOTALL);

  @Override
  public void parse(String data, TextComposite parent) {
    Matcher matcher = PARAGRAPH_PATTERN.matcher(data.trim());

    while (matcher.find()) {
      String paragraphText = matcher.group(1).trim();
      if (paragraphText.isEmpty()) {
        continue;
      }

      TextComposite paragraph =
              new TextComposite(TextComponentType.PARAGRAPH);
      parent.add(paragraph);

      if (next != null) {
        next.parse(paragraphText, paragraph);
      }
    }
  }
}