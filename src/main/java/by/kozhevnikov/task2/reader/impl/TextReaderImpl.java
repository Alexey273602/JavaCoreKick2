package by.kozhevnikov.task2.reader.impl;

import by.kozhevnikov.task2.exception.TextException;
import by.kozhevnikov.task2.reader.TextReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class TextReaderImpl implements TextReader {

  private static final Logger logger =
          LogManager.getLogger(TextReaderImpl.class);

  @Override
  public String read(String path) throws TextException {
    try {
      logger.info("Reading file: {}", path);
      String content = Files.readString(Path.of(path));
      return content;
    } catch (IOException e) {
      logger.error("Failed to read file: {}", path, e);
      throw new TextException("Error reading file: " + path, e);
    }
  }

}
