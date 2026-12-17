package lab.narrator;

import java.util.Random;

public class Phrases {
  private final Random random;

  public Phrases(Random random) {
    this.random = random;
  }

  public String pick(String... variants) {
    if (variants.length == 0) {
      throw new IllegalArgumentException("variants must not be empty");
    }
    return variants[random.nextInt(variants.length)];
  }
}
