package lab.fight;

import java.util.Random;

import lab.event.Notifiable;

public class FightService {
  private final static int MAX_ROUNDS = 20;

  private final Notifiable events;
  private final Random random;  

  public FightService(Notifiable events, Random random) {
    this.events = events;
    this.random = random;
  }

  public void fight(Fighter first, Fighter second, FightMode mode) {
    events.notify(new FightStartedEvent(first.character(), second.character()));

    for (int i = 0; i < MAX_ROUNDS; ++i) {
      turn(first, second);
      if (!mode.canContinue(second.character())) {
        finish(first, second);
        return;
      }

      turn(second, first);
      if (!mode.canContinue(first.character())) {
        finish(first, second);
        return;
      }
    }

    events.notify(new FightStalemateEvent(first.character(), second.character()));
  }

  private void turn(Fighter attacker, Fighter target) {
    if (!attacker.character().canAct()) {
      return;
    }

    if (random.nextDouble() > attacker.weapon().getAccuracy()) {
      events.notify(new MissEvent(attacker.character(), attacker.weapon()));
      return;
    }

    attacker.weapon().attack(target.character());
    events.notify(new AttackEvent(attacker.character(), attacker.weapon(), target.character()));
  }

  private void finish(Fighter winner, Fighter loser) {
    events.notify(new FightFinishedEvent(winner.character(), loser.character()));
  }
}
