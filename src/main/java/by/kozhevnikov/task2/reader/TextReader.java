package by.kozhevnikov.task2.reader;

import by.kozhevnikov.task2.exception.TextException;

public interface TextReader {
  String read(String path) throws TextException;
}