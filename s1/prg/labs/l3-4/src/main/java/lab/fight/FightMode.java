package lab.fight;

import lab.character.Character;

public enum FightMode {
  KNOCKOUT(30),
  DEATH(0);

  private int healthLimit = 0;
  
  FightMode(int healthLimit) {
    this.healthLimit = healthLimit;
  }

  public boolean canContinue(Character character) {
    return character.getHealth() > healthLimit;
  }
}
