package by.kozhevnikov.task2.parser.impl;

import by.kozhevnikov.task2.entity.TextComponentType;
import by.kozhevnikov.task2.entity.impl.TextComposite;

public class TextParser extends AbstractParser {

  @Override
  public void parse(String data, TextComposite parent) {
    TextComposite text =
            new TextComposite(TextComponentType.TEXT);
    parent.add(text);

    if (next != null) {
      next.parse(data, text);
    }
  }
}
