package lab.relation;

public enum Relation{
  HOSTILE("враждебно"),
  SCARED("напуганно"),
  WARY("взволнованно"),
  FRIENDLY("дружественно");
  
  String text;

  Relation(String text) {
    this.text = text;
  }

  @Override
  public String toString() {
    return text;
  }
}
