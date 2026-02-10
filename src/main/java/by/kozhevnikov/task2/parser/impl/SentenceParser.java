package by.kozhevnikov.task2.parser.impl;

import by.kozhevnikov.task2.entity.TextComponentType;
import by.kozhevnikov.task2.entity.impl.TextComposite;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SentenceParser extends AbstractParser {

  private static final Pattern LEXEME_PATTERN =
          Pattern.compile("\\S+");

  @Override
  public void parse(String data, TextComposite parent) {
    Matcher matcher = LEXEME_PATTERN.matcher(data);

    while (matcher.find()) {
      TextComposite lexeme =
              new TextComposite(TextComponentType.LEXEME);
      parent.add(lexeme);

      if (next != null) {
        next.parse(matcher.group(), lexeme);
      }
    }
  }
}