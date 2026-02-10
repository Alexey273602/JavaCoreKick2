package by.kozhevnikov.task2.entity.impl;

import by.kozhevnikov.task2.entity.TextComponent;
import by.kozhevnikov.task2.entity.TextComponentType;
import by.kozhevnikov.task2.exception.TextException;

import java.util.Collection;
import java.util.Collections;

public class TextLeaf implements TextComponent {

  private final char symbol;

  public TextLeaf(char symbol) {
    this.symbol = symbol;
  }

  @Override
  public void add(TextComponent component) {
    throw new TextException("Cannot add text components to a TextLeaf");
  }

  @Override
  public Collection<? extends TextComposite> getChildren() {
    return Collections.emptyList();
  }

  @Override
  public TextComponentType getType() {
    return TextComponentType.SYMBOL;
  }

  @Override
  public String restore() {
    return String.valueOf(symbol);
  }
}
