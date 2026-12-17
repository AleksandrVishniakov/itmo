package lab.output;

public interface Output {
  public void line(String text);
  public void linef(String format, Object... args);
}
