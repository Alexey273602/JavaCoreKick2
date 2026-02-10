package by.kozhevnikov.task2.entity;

import java.util.Collection;

public interface TextComponent {
  void add(TextComponent component);
  Collection<? extends TextComponent> getChildren();
  TextComponentType getType();
  String restore();
}

