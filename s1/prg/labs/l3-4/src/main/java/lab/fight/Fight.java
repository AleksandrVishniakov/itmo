package lab.fight;

import lab.weapon.Weapon;

import java.util.Random;

import lab.character.Character;
import lab.character.HealthStatus;
import lab.event.EventBus;

public class Fight {
  private Character fighter1;
  private Character fighter2;
  private Weapon weapon1;
  private Weapon weapon2;
  private EventBus eventBus;
  private boolean untilDead;

  public Fight(Character fighter1, Weapon weapon1,
  Character fighter2, Weapon weapon2, EventBus eventBus, boolean untilDead) {
    this.fighter1 = fighter1;
    this.fighter2 = fighter2;
    this.weapon1 = weapon1;
    this.weapon2 = weapon2;
    this.untilDead = untilDead;
    this.eventBus = eventBus;

    System.out.println("Сражаются " + fighter1 + " и " + fighter2);
  }

  public void go() {
    int turn = 0;
    Random random = new Random();
    
    while(needToContinue()) {
      if ((turn %2 == 0) && (weapon1 != null) && (fighter1.getHealthStatus().equals(HealthStatus.ALIVE))) {
        if (random.nextDouble() <= weapon1.getAccuracy()) {
          System.out.println(fighter1 + " использует " + weapon1);
          weapon1.attack(fighter2);
        } else {
          System.out.println(fighter1 + " промахнулся");
        }
      } else if ((turn % 2 == 1) && (weapon2 != null) && (fighter2.getHealthStatus().equals(HealthStatus.ALIVE))) {
        if (random.nextDouble() <= weapon2.getAccuracy()) {
          System.out.println(fighter2 + " использует " + weapon2);
          weapon2.attack(fighter1);
        } else {
          System.out.println(fighter2 + " промахнулся");         
        }
      }

      turn++;
    }

    if (fighter1.getHealthStatus() == HealthStatus.ALIVE) {
      System.out.println(fighter1 + " победил");
      eventBus.notify(new FightFinishedEvent(fighter1, fighter2));
    } else {
      System.out.println(fighter2 + " победил");
      eventBus.notify(new FightFinishedEvent(fighter2, fighter1));
    }
  }

  private boolean needToContinue() {
    if (untilDead) {
      return fighter1.isAlive() && fighter2.isAlive();
    }

    return (fighter1.getHealthStatus() == HealthStatus.ALIVE) && (fighter2.getHealthStatus() == HealthStatus.ALIVE);
  }
}
