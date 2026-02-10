package by.kozhevnikov.task2.parser.impl;

import by.kozhevnikov.task2.entity.impl.TextComposite;
import by.kozhevnikov.task2.entity.impl.TextLeaf;

public class LexemeParser extends AbstractParser {

  @Override
  public void parse(String data, TextComposite parent) {
    for (char ch : data.toCharArray()) {
      parent.add(new TextLeaf(ch));
    }
  }
}
