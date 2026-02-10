package by.kozhevnikov.task2.service;

import by.kozhevnikov.task2.entity.impl.TextComposite;
import by.kozhevnikov.task2.exception.TextException;

import java.util.List;
import java.util.Map;

public interface TextService {

  TextComposite parseText(String filePath) throws TextException;

  String restoreText(TextComposite root);

  Map.Entry<String, Integer> findMostCommonWordInSentences(TextComposite text);

  List<TextComposite> sortSentencesByLexemeCount(TextComposite text);

  void swapFirstLastLexemeInSentences(TextComposite text);

}
