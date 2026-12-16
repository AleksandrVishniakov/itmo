package lab.narrator;

import lab.action.GestureEvent;
import lab.action.GoalChangedEvent;
import lab.action.ShoutEvent;
import lab.action.WantServeEvent;
import lab.event.Subscribable;
import lab.fight.AttackEvent;
import lab.fight.CharacterKilledEvent;
import lab.fight.CharacterKnockedOutEvent;
import lab.fight.FightFinishedEvent;
import lab.fight.FightStalemateEvent;
import lab.fight.FightStartedEvent;
import lab.fight.MissEvent;
import lab.loot.ItemsPickedUpEvent;
import lab.movement.MovementEvent;
import lab.movement.MovementType;
import lab.output.Output;
import lab.reaction.SwimmingObservedEvent;
import lab.relation.Relation;
import lab.relation.RelationChangedEvent;

public class Narrator {
  private final Output out;

  public Narrator(Output output) {
    this.out = output;
  }

  public void register(Subscribable events) {
    events.subscribe(MovementEvent.class, this::onMovement);
    events.subscribe(RelationChangedEvent.class, this::onRelationChange);
    events.subscribe(GoalChangedEvent.class, this::onGoalChange);
    events.subscribe(ItemsPickedUpEvent.class, this::onItemPickUp);
    events.subscribe(FightStartedEvent.class, this::onFightStart);
    events.subscribe(FightFinishedEvent.class, this::onFightFinish);
    events.subscribe(FightStalemateEvent.class, this::onStalemate);
    events.subscribe(AttackEvent.class, this::onAttack);
    events.subscribe(MissEvent.class, this::onMiss);
    events.subscribe(ShoutEvent.class, this::onShout);
    events.subscribe(SwimmingObservedEvent.class, this::onSwimmingObserve);
    events.subscribe(CharacterKnockedOutEvent.class, this::onKnockedOut);
    events.subscribe(CharacterKilledEvent.class, this::onKilled);
    events.subscribe(GestureEvent.class, this::onGesture);
    events.subscribe(WantServeEvent.class, this::onWantServe);
  }

  private void onMovement(MovementEvent e) {
    out.linef("%s %s из %s в %s", e.character(), verb(e.type()), e.from(), e.to());
  }

  private void onRelationChange(RelationChangedEvent e) {
    out.linef("%s теперь относится к %s %s", e.character(), e.target(), relation(e.relation()));
  }

  private void onSwimmingObserve(SwimmingObservedEvent e) {
    Double time1 = e.victimResult().time();
    Double time2 = e.pursuerResult().time();

    out.linef("%s заметил, что %s переплыл в %.2f раз быстрее, чем %s", e.observer(), e.victimResult().character(),
        time2 / time1, e.pursuerResult().character());
  }

  private void onGoalChange(GoalChangedEvent e) {
    out.linef("%s решил %s", e.character(), e.goal());
  }

  private void onItemPickUp(ItemsPickedUpEvent e) {
    out.linef("%s подобрал %d %s", e.character(), e.items().size(), e.items().getFirst());
  }

  private void onFightStart(FightStartedEvent e) {
    out.linef("%s начал бой против %s", e.first(), e.second());
  }

  private void onFightFinish(FightFinishedEvent e) {
    out.linef("%s победил", e.winner());
  }

  private void onAttack(AttackEvent e) {
    out.linef("%s атакует %s с помощью %s", e.attacker(), e.target(), e.weapon());
  }

  private void onMiss(MissEvent e) {
    out.linef("%s промахнулся", e.attacker());
  }

  private void onStalemate(FightStalemateEvent e) {
    out.linef("%s и %s не смогли определить победителя", e.first(), e.second());
  }

  private void onShout(ShoutEvent e) {
    out.linef("%s закричал", e.character());
  }

  private void onKnockedOut(CharacterKnockedOutEvent e) {
    out.linef("%s оглушён", e.victim());
  }

  private void onKilled(CharacterKilledEvent e) {
    out.linef("%s убил %s на месте", e.killer(), e.victim());
  }

  private void onGesture(GestureEvent e) {
    out.linef("%s делает знак %s: %s", e.character(), e.target(), e.gesture());
  }

  private void onWantServe(WantServeEvent e) {
    out.linef("%s падает на колени, целует землю и ставит ногу %s себе на голову", e.servant(), e.master());
  }

  private String verb(MovementType type) {
    return switch (type) {
      case WALK -> "идёт";
      case RUN -> "бежит";
      case SWIM -> "плывёт";
      case RUN_DOWNSTAIRS -> "сбегает по лестницам";
      case GO_DOWN -> "спускается";
      case CLIMB_UP -> "взбирается";
    };
  }

  private String relation(Relation relation) {
    return switch (relation) {
      case HOSTILE -> "враждебно";
      case SCARED -> "напуганно";
      case WARY -> "с опаской";
      case FRIENDLY -> "дружественно";
    };
  }
}
