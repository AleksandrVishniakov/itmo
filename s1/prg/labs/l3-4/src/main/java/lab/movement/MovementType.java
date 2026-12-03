package lab.movement;

public enum MovementType {
  WALK("идти"),
  RUN("бежать"),
  SWIM("плыть");

  String text;

  MovementType(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
