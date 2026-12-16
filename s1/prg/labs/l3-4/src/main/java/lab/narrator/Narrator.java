package lab.narrator;

import lab.action.AimEvent;
import lab.action.ApproachEvent;
import lab.action.BeheadEvent;
import lab.action.BodyInspectedEvent;
import lab.action.CharacterRecoveredEvent;
import lab.action.ConfusedEvent;
import lab.action.GestureEvent;
import lab.action.GoalChangedEvent;
import lab.action.HumanVoiceHeardEvent;
import lab.action.NotFireEvent;
import lab.action.ShakeEvent;
import lab.action.ShoutEvent;
import lab.action.SpeechEvent;
import lab.action.SurprisedEvent;
import lab.action.WantServeEvent;
import lab.event.Subscribable;
import lab.fight.AttackEvent;
import lab.fight.CharacterKilledEvent;
import lab.fight.CharacterKnockedOutEvent;
import lab.fight.FightFinishedEvent;
import lab.fight.FightStalemateEvent;
import lab.fight.FightStartedEvent;
import lab.fight.GunshotEvent;
import lab.fight.MissEvent;
import lab.loot.ItemTransferredEvent;
import lab.loot.ItemsPickedUpEvent;
import lab.movement.MovementEvent;
import lab.movement.MovementType;
import lab.output.Output;
import lab.reaction.SwimmingObservedEvent;
import lab.relation.Relation;
import lab.relation.RelationChangedEvent;

public class Narrator {
  private final Output out;
  private final Phrases phrases;

  public Narrator(Output output, Phrases phrases) {
    this.out = output;
    this.phrases = phrases;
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
    events.subscribe(CharacterRecoveredEvent.class, this::onRecovered);
    events.subscribe(ItemTransferredEvent.class, this::onItemTransferred);
    events.subscribe(GunshotEvent.class, this::onGunshot);
    events.subscribe(NotFireEvent.class, this::onNotFire);
    events.subscribe(AimEvent.class, this::onAim);
    events.subscribe(ConfusedEvent.class, this::onConfused);
    events.subscribe(ApproachEvent.class, this::onApproach);
    events.subscribe(ShakeEvent.class, this::onShake);
    events.subscribe(SpeechEvent.class, this::onSpeech);
    events.subscribe(HumanVoiceHeardEvent.class, this::onHumanVoice);
    events.subscribe(BeheadEvent.class, this::onBehead);
    events.subscribe(SurprisedEvent.class, this::onSurprised);
    events.subscribe(BodyInspectedEvent.class, this::onBodyInspected);
  }

  private void onMovement(MovementEvent e) {
    String format = phrases.pick(
        "%s %s из %s в %s",
        "%s %s: из %s прямиком в %s",
        "%s %s, оставив позади %s, к %s");
    out.linef(format, e.character(), verb(e.type()), e.from(), e.to());
  }

  private void onRelationChange(RelationChangedEvent e) {
    String format = phrases.pick(
        "%s теперь относится к %s %s",
        "%s начал относиться к %s %s",
        "%s стал относиться к %s %s");
    out.linef(format, e.character(), e.target(), relation(e.relation()));
  }

  private void onSwimmingObserve(SwimmingObservedEvent e) {
    double time1 = e.victimResult().time();
    double time2 = e.pursuerResult().time();

    String format = phrases.pick(
        "%s заметил, что %s переплыл в %.2f раз быстрее, чем %s",
        "%s увидел: %s переплыл в %.2f раз быстрее, чем %s",
        "%s отметил, что %s справился в %.2f раз быстрее, чем %s");
    out.linef(format, e.observer(), e.victimResult().character(),
        time2 / time1, e.pursuerResult().character());
  }

  private void onGoalChange(GoalChangedEvent e) {
    String format = phrases.pick(
        "%s решил %s",
        "%s задумал %s",
        "%s поставил перед собой цель: %s");
    out.linef(format, e.character(), e.goal());
  }

  private void onItemPickUp(ItemsPickedUpEvent e) {
    String format = phrases.pick(
        "%s подобрал %d %s",
        "%s взял себе %d %s",
        "%s забрал %d %s");
    out.linef(format, e.character(), e.items().size(), e.items().getFirst());
  }

  private void onFightStart(FightStartedEvent e) {
    String format = phrases.pick(
        "%s начал бой против %s",
        "%s напал на %s",
        "%s вступил в схватку с %s");
    out.linef(format, e.first(), e.second());
  }

  private void onFightFinish(FightFinishedEvent e) {
    String format = phrases.pick(
        "%s победил",
        "%s одержал верх",
        "%s вышел из боя победителем");
    out.linef(format, e.winner());
  }

  private void onAttack(AttackEvent e) {
    String format = phrases.pick(
        "%s атакует %s с помощью %s",
        "%s бьёт %s, используя %s",
        "%s обрушивается на %s, пуская в ход %s");
    out.linef(format, e.attacker(), e.target(), e.weapon());
  }

  private void onMiss(MissEvent e) {
    String format = phrases.pick(
        "%s промахнулся",
        "%s не попал в цель",
        "у %s ничего не вышло");
    out.linef(format, e.attacker());
  }

  private void onStalemate(FightStalemateEvent e) {
    String format = phrases.pick(
        "%s и %s не смогли определить победителя",
        "бой между %s и %s ничем не закончился",
        "%s и %s так и не одолели друг друга");
    out.linef(format, e.first(), e.second());
  }

  private void onShout(ShoutEvent e) {
    String format = phrases.pick(
        "%s закричал",
        "%s громко крикнул",
        "%s подал голос");
    out.linef(format, e.character());
  }

  private void onKnockedOut(CharacterKnockedOutEvent e) {
    String format = phrases.pick(
        "%s оглушён",
        "%s падает без чувств",
        "%s теряет сознание и валится на землю");
    out.linef(format, e.victim());
  }

  private void onKilled(CharacterKilledEvent e) {
    String format = phrases.pick(
        "%s убил %s на месте",
        "%s прикончил %s",
        "%s сразил %s наповал");
    out.linef(format, e.killer(), e.victim());
  }

  private void onGesture(GestureEvent e) {
    String format = phrases.pick(
        "%s делает знак %s: %s",
        "%s показывает %s жестом: %s",
        "%s знаками даёт понять %s: %s");
    out.linef(format, e.character(), e.target(), e.gesture());
  }

  private void onWantServe(WantServeEvent e) {
    String format = phrases.pick(
        "%s падает на колени, целует землю и ставит ногу %s себе на голову",
        "%s целует землю и ставит ногу %s себе на голову, клянясь в верности",
        "%s опускается на колени и кладёт ногу %s себе на голову в знак покорности");
    out.linef(format, e.servant(), e.master());
  }

  private void onRecovered(CharacterRecoveredEvent e) {
    String format = phrases.pick(
        "%s приходит в себя",
        "%s очнулся и сел на землю",
        "%s начинает оправляться от удара");
    out.linef(format, e.character());
  }

  private void onItemTransferred(ItemTransferredEvent e) {
    String format = phrases.pick(
        "%s получил от %s %s",
        "%s забрал у %s %s",
        "%s взял у %s %s");
    out.linef(format, e.to(), e.from(), e.item());
  }

  private void onGunshot(GunshotEvent e) {
    String format = phrases.pick(
        "%s стреляет, и над берегом гремит выстрел",
        "%s выпалил, раздались огонь и треск",
        "выстрел %s разорвал тишину");
    out.linef(format, e.shooter());
  }

  private void onNotFire(NotFireEvent e) {
    String format = phrases.pick(
        "%s не стал стрелять, чтобы не привлечь внимания остальных дикарей",
        "%s побоялся шума выстрела и решил обойтись без стрельбы",
        "%s придержал ружьё: выстрел мог выдать его");
    out.linef(format, e.character());
  }

  private void onApproach(ApproachEvent e) {
    String format = phrases.pick(
        "%s делает несколько шагов к %s и останавливается",
        "%s робко приближается к %s и снова замирает",
        "%s подходит ближе к %s и вновь останавливается");
    out.linef(format, e.character(), e.target());
  }

  private void onShake(ShakeEvent e) {
    String format = phrases.pick(
        "%s весь дрожит, как в лихорадке",
        "%s трясётся от страха",
        "%s дрожит всем телом");
    out.linef(format, e.character());
  }

  private void onSpeech(SpeechEvent e) {
    String format = phrases.pick(
        "%s говорит %s несколько слов на своём языке",
        "%s что-то говорит %s на непонятном наречии",
        "%s обращается к %s на чужом языке");
    out.linef(format, e.speaker(), e.listener());
  }

  private void onHumanVoice(HumanVoiceHeardEvent e) {
    String format = phrases.pick(
        "%s впервые за %d лет слышит человеческий голос",
        "для %s это первый человеческий голос за %d лет",
        "%s не слышал чужой речи %d лет");
    out.linef(format, e.listener(), e.years());
  }

  private void onAim(AimEvent e) {
    String format = phrases.pick(
        "%s целится в %s",
        "%s берёт %s на прицел",
        "%s направляет оружие на %s");
    out.linef(format, e.attacker(), e.target());
  }

  private void onConfused(ConfusedEvent e) {
    String format = phrases.pick(
        "%s напуган огнём и треском выстрела и не знает, бежать ли ему",
        "%s растерялся от грохота и замер на месте",
        "%s оглушён выстрелом и не решается двинуться");
    out.linef(format, e.character());
  }

  private void onBehead(BeheadEvent e) {
    String format = phrases.pick(
        "%s одним взмахом тесака снёс голову %s",
        "%s ловко отсёк голову %s одним ударом",
        "%s проворно обезглавил %s");
    out.linef(format, e.executioner(), e.victim());
  }

  private void onSurprised(SurprisedEvent e) {
    String format = phrases.pick(
        "%s удивлён, как ловко %s владеет тесаком",
        "%s поражён умением %s обращаться с клинком",
        "%s не ожидал такой сноровки от %s");
    out.linef(format, e.character(), e.target());
  }

  private void onBodyInspected(BodyInspectedEvent e) {
    String format = phrases.pick(
        "%s в недоумении осматривает тело %s: поворачивает на один бок, потом на другой, разглядывает рану",
        "%s долго разглядывает убитого %s, переворачивает его и осматривает рану",
        "%s останавливается над трупом %s, поворачивает его и изучает рану");
    out.linef(format, e.inspector(), e.body());
  }

  private String verb(MovementType type) {
    return switch (type) {
      case WALK -> phrases.pick("идёт", "шагает");
      case RUN -> phrases.pick("бежит", "мчится");
      case SWIM -> phrases.pick("плывёт", "переправляется вплавь");
      case RUN_DOWNSTAIRS -> phrases.pick("сбегает по лестницам", "спешно сбегает по лестницам");
      case GO_DOWN -> phrases.pick("спускается", "сходит вниз");
      case CLIMB_UP -> phrases.pick("взбирается", "поднимается");
    };
  }

  private String relation(Relation relation) {
    return switch (relation) {
      case HOSTILE -> phrases.pick("враждебно", "недоброжелательно");
      case SCARED -> phrases.pick("напуганно", "со страхом");
      case WARY -> phrases.pick("с опаской", "настороженно");
      case FRIENDLY -> phrases.pick("дружественно", "доверчиво");
    };
  }
}
