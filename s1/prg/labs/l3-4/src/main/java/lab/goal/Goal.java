package lab.goal;

public enum Goal {
  RESCUE_FRIDAY("спасти жизнь несчастного"),
  SERVE_ROBINSON("служить Робинзону до гроба");

  private String text;

  Goal(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
