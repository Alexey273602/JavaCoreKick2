package by.kozhevnikov.task2.parser.impl;

import by.kozhevnikov.task2.entity.impl.TextComposite;
import by.kozhevnikov.task2.parser.CustomParser;

public abstract class AbstractParser implements CustomParser {

  protected CustomParser next;

  @Override
  public void setNext(CustomParser next) {
    this.next = next;
  }

  @Override
  public abstract void parse(String data, TextComposite parent);
}
