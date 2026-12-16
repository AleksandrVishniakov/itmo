package lab.action;

public enum Gesture {
  TURN_BACK("воротиться"),
  CALL_BACK("подойти ко мне"),
  CALM("не бойся"),
  FOLLOW("следовать за мной");

  private final String text;

  Gesture(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
