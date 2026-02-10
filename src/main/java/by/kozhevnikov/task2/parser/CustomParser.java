package by.kozhevnikov.task2.parser;

import by.kozhevnikov.task2.entity.impl.TextComposite;

public interface CustomParser {
  void setNext(CustomParser next);
  void parse(String data, TextComposite parent);
}
