package lab.character;

public enum HealthStatus {
  ALIVE("жив"),
  FAINTED("упал оглушенный"),
  DEAD("погиб");

  String text;

  HealthStatus(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
