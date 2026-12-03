package lab.movement;

public enum MovementType {
  WALK("идти"),
  RUN("бежать"),
  SWIM("плыть"),
  RUN_DOWNSTAIRS("сбежать по лестницам"),
  GO_DOWN("спуститься"),
  CLIMP_UP("взобраться");

  String text;

  MovementType(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
