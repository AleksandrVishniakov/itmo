package lab;

import java.util.List;
import java.util.Random;

import lab.action.ActionService;
import lab.action.Gesture;
import lab.character.Character;
import lab.event.EventBus;
import lab.event.ImmediateEventBus;
import lab.fight.FightMode;
import lab.fight.FightService;
import lab.fight.Fighter;
import lab.goal.Goal;
import lab.location.Bay;
import lab.location.Forest;
import lab.location.Mountain;
import lab.location.Shore;
import lab.location.Slope;
import lab.loot.Head;
import lab.loot.LootService;
import lab.movement.GraphMovementService;
import lab.movement.MovementProfile;
import lab.movement.MovementService;
import lab.movement.MovementType;
import lab.narrator.Narrator;
import lab.narrator.Phrases;
import lab.output.ConsoleOutput;
import lab.output.Output;
import lab.reaction.FearOfGunshotReaction;
import lab.reaction.FearOfShoutReaction;
import lab.reaction.FearOfWinnerReaction;
import lab.reaction.FollowReaction;
import lab.reaction.FriendshipOnRescueGoalReaction;
import lab.reaction.HearVoiceReaction;
import lab.reaction.Reaction;
import lab.reaction.ShakeOnApproachReaction;
import lab.reaction.SurpriseOnBeheadReaction;
import lab.reaction.SwimmingObserveReaction;
import lab.reaction.TrustOnGestureReaction;
import lab.reaction.WantServeOnFriendshipReaction;
import lab.relation.RelationService;
import lab.storage.Item;
import lab.weapon.Quiver;
import lab.weapon.firearm.Rifle;
import lab.weapon.melee.Tesak;
import lab.weapon.ranged.Bow;

public class Main {
  public static void main(String[] args) {
    Random random = new Random();
    Output out = new ConsoleOutput();
    EventBus bus = new ImmediateEventBus();

    Narrator narrator = new Narrator(out, new Phrases(random));
    narrator.register(bus);

    MovementService movementService = new GraphMovementService(bus);
    RelationService relationService = new RelationService(bus);
    ActionService actionService = new ActionService(bus);
    LootService lootService = new LootService(bus);
    FightService fightService = new FightService(bus, random);

    Shore shore = new Shore("берег");
    Bay bay = new Bay("бухточка");
    Mountain mountain = new Mountain("гора");
    Slope slope = new Slope("склон холма");
    Shore meetingPoint = new Shore("место встречи с дикарями");
    Forest forest = new Forest("глубь острова");

    movementService.connectBoth(shore, bay, 50, MovementType.SWIM);
    movementService.connect(mountain.top(), mountain.foothill(), 30, MovementType.RUN_DOWNSTAIRS);
    movementService.connect(mountain.foothill(), mountain.top(), 30, MovementType.CLIMB_UP);
    movementService.connect(mountain.top(), mountain.otherSide(), 30, MovementType.GO_DOWN);
    movementService.connect(mountain.otherSide(), slope, 40, MovementType.GO_DOWN);
    movementService.connectBoth(slope, shore, 60, MovementType.RUN);
    movementService.connect(shore, meetingPoint, 10, MovementType.WALK);
    movementService.connect(meetingPoint, forest, 80, MovementType.WALK);
    movementService.connect(shore, forest, 80, MovementType.WALK);

    List<Item> rifles = List.of(new Rifle(140, 0.7), new Rifle(140, 0.7));
    Bow bow = new Bow(1, 0.1);

    mountain.foothill().getStorage().putAll(rifles);

    Character robinson = new Character(
        "Робинзон",
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            null));
    robinson.setLocation(mountain.top());
    robinson.getInventory().put(new Tesak(150, 0.9));
    robinson.setYearsAlone(25);

    Character friday = new Character(
        "беглец",
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(14.0)));
    friday.setLocation(bay);

    Character bandit1 = new Character(
        "дикарь 1",
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(7.0)));
    bandit1.setLocation(bay);

    Character bandit2 = new Character(
        "дикарь 2",
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(7.0)));
    bandit2.setLocation(bay);
    bandit2.getInventory().put(bow);
    bandit2.getInventory().put(new Quiver());

    relationService.setCharacters(List.of(robinson, friday, bandit1, bandit2));

    List<Reaction> reactions = List.of(
        new FriendshipOnRescueGoalReaction(robinson, friday, bus, relationService),
        new FearOfShoutReaction(friday, bus, relationService),
        new FearOfWinnerReaction(bandit2, bus, relationService),
        new SwimmingObserveReaction(robinson, friday, bandit2, bus),
        new TrustOnGestureReaction(friday, bus, relationService),
        new WantServeOnFriendshipReaction(friday, robinson, bus, actionService),
        new FearOfGunshotReaction(friday, bus, actionService),
        new ShakeOnApproachReaction(friday, bus, relationService, actionService),
        new HearVoiceReaction(robinson, bus, actionService),
        new SurpriseOnBeheadReaction(robinson, bus, actionService),
        new FollowReaction(friday, robinson, bus, movementService));
    reactions.forEach(Reaction::register);

    // ---------------- Start -------------------

    try {
      movementService.move(friday, shore);
      movementService.move(bandit1, shore);
      movementService.move(bandit2, shore);
    } catch (Exception e) {
      System.err.println(e.toString());
      return;
    }

    actionService.assignGoal(robinson, Goal.RESCUE_FRIDAY);

    try {
      movementService.move(robinson, mountain.foothill());
      lootService.pickUp(robinson, Rifle.class);
      movementService.move(robinson, mountain.top());
      movementService.move(robinson, mountain.otherSide());
      movementService.move(robinson, slope);
      movementService.move(robinson, shore);
    } catch (Exception e) {
      System.err.println(e.toString());
      return;
    }

    actionService.shout(robinson);
    actionService.gesture(robinson, friday, Gesture.TURN_BACK);

    try {
      movementService.move(robinson, meetingPoint);
    } catch (Exception e) {
      System.err.println(e.toString());
      return;
    }

    actionService.notFire(robinson);

    fightService.fight(
        new Fighter(robinson, robinson.getInventory().peek(Rifle.class).stock()),
        new Fighter(bandit1, null),
        FightMode.KNOCKOUT);

    actionService.aim(bandit2, robinson);

    fightService.fight(
        new Fighter(robinson, robinson.getInventory().peek(Rifle.class)),
        new Fighter(bandit2, bandit2.getInventory().peek(Bow.class)),
        FightMode.DEATH);

    actionService.gesture(robinson, friday, Gesture.CALL_BACK);
    actionService.approach(friday, robinson);
    actionService.gesture(robinson, friday, Gesture.SMILE);
    actionService.gesture(robinson, friday, Gesture.CALM);
    actionService.gesture(robinson, friday, Gesture.HELP_UP);
    actionService.gesture(robinson, friday, Gesture.TOUCH_SHOULDER);
    actionService.gesture(robinson, friday, Gesture.POINT_AT);
    actionService.speak(friday, robinson);

    actionService.recover(bandit1, 25);

    actionService.aim(robinson, bandit1);
    actionService.gesture(friday, robinson, Gesture.ASK_WEAPON);
    lootService.transfer(robinson, friday, Tesak.class);

    fightService.fight(
        new Fighter(friday, friday.getInventory().peek(Tesak.class)),
        new Fighter(bandit1, null),
        FightMode.DEATH);

    if (!bandit1.isAlive()) {
      actionService.behead(friday, bandit1);
      lootService.transfer(friday, robinson, Tesak.class);
      lootService.transfer(friday, robinson, Head.class);
    }

    if (!bandit2.isAlive()) {
      actionService.gesture(friday, robinson, Gesture.ASK_PERMISSION);
      actionService.gesture(robinson, friday, Gesture.ALLOW);
      actionService.inspect(friday, bandit2);
      lootService.transfer(bandit2, friday, Bow.class);
      lootService.transfer(bandit2, friday, Quiver.class);
    }

    actionService.gesture(robinson, friday, Gesture.WARN_DANGER);
    actionService.gesture(robinson, friday, Gesture.FOLLOW);

    try {
      movementService.move(robinson, forest);
    } catch (Exception e) {
      System.err.println(e.toString());
    }
  }
}
