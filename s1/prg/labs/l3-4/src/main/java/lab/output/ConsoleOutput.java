package lab.output;

public class ConsoleOutput implements Output {
  @Override
  public void line(String text) {
    System.out.println(text);
  }

  @Override
  public void linef(String format, Object... args) {
    System.out.printf(format + "\n", args);
  }
}
