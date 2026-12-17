package lab.action;

public enum Gesture {
  TURN_BACK("воротиться"),
  CALL_BACK("подойти ко мне"),
  CALM("не бойся"),
  FOLLOW("следовать за мной"),
  SMILE("ласково улыбнуться"),
  HELP_UP("поднять с земли"),
  TOUCH_SHOULDER("потрепать по плечу"),
  POINT_AT("обратить внимание на врага"),
  ASK_WEAPON("дать тесак"),
  ASK_PERMISSION("позволить посмотреть на убитого"),
  ALLOW("можно"),
  WARN_DANGER("здесь опасно, надо уходить");

  private final String text;

  Gesture(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
