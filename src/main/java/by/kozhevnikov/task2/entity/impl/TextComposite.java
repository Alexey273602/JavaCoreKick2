package by.kozhevnikov.task2.entity.impl;

import by.kozhevnikov.task2.entity.TextComponent;
import by.kozhevnikov.task2.entity.TextComponentType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class TextComposite implements TextComponent {

  private final List<TextComponent> children = new ArrayList<>();
  private final TextComponentType type;

  public TextComposite(TextComponentType type) {
    this.type = type;
  }

  @Override
  public void add(TextComponent component) {
    children.add(component);
  }

  @Override
  public Collection<? extends TextComponent> getChildren() {
    return List.copyOf(children);
  }

  @Override
  public TextComponentType getType() {
    return type;
  }

  @Override
  public String restore() {
    return switch (type) {
      case TEXT -> children.stream()
              .map(TextComponent::restore)
              .collect(Collectors.joining("\n\n"));
      case PARAGRAPH, SENTENCE -> children.stream()
              .map(TextComponent::restore)
              .collect(Collectors.joining(" "));
      case LEXEME -> children.stream()
              .map(TextComponent::restore)
              .collect(Collectors.joining());
      case SYMBOL -> children.isEmpty() ? "" : children.get(0).restore();
      default -> children.stream()
              .map(TextComponent::restore)
              .collect(Collectors.joining());
    };
  }

  public List<TextComponent> getChildrenMutable() {
    return children;
  }

}
