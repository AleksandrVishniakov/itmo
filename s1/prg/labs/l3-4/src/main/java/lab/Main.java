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
import lab.location.Mountain;
import lab.location.Shore;
import lab.loot.LootService;
import lab.movement.GraphMovementService;
import lab.movement.MovementProfile;
import lab.movement.MovementService;
import lab.movement.MovementType;
import lab.narrator.Narrator;
import lab.output.ConsoleOutput;
import lab.output.Output;
import lab.reaction.FearOfShoutReaction;
import lab.reaction.FearOfWinnerReaction;
import lab.reaction.FriendshipOnRescueGoalReaction;
import lab.reaction.Reaction;
import lab.reaction.SwimmingObserveReaction;
import lab.reaction.TrustOnGestureReaction;
import lab.reaction.WantServeOnFriendshipReaction;
import lab.relation.RelationService;
import lab.storage.Item;
import lab.weapon.firearm.Rifle;
import lab.weapon.ranged.Bow;

public class Main {
  public static void main(String[] args) {
    Random random = new Random();
    Output out = new ConsoleOutput();
    EventBus bus = new ImmediateEventBus();

    Narrator narrator = new Narrator(out);
    narrator.register(bus);

    MovementService movementService = new GraphMovementService(bus);
    RelationService relationService = new RelationService(bus);
    ActionService actionService = new ActionService(bus);
    LootService lootService = new LootService(bus);
    FightService fightService = new FightService(bus, random);

    Shore shore = new Shore("берег");
    Bay bay = new Bay("бухточка");
    Mountain mountain = new Mountain("гора");

    movementService.connectBoth(shore, bay, 50, MovementType.SWIM);
    movementService.connect(mountain.top(), mountain.foothill(), 30, MovementType.RUN_DOWNSTAIRS);
    movementService.connect(mountain.foothill(), mountain.top(), 30, MovementType.CLIMB_UP);
    movementService.connect(mountain.top(), mountain.otherSide(), 30, MovementType.GO_DOWN);
    movementService.connectBoth(mountain.otherSide(), shore, 100, MovementType.RUN);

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

    relationService.setCharacters(List.of(robinson, friday, bandit1, bandit2));

    List<Reaction> reactions = List.of(
        new FriendshipOnRescueGoalReaction(robinson, friday, bus, relationService),
        new FearOfShoutReaction(friday, bus, relationService),
        new FearOfWinnerReaction(bandit2, bus, relationService),
        new SwimmingObserveReaction(robinson, friday, bandit2, bus),
        new TrustOnGestureReaction(friday, bus, relationService),
        new WantServeOnFriendshipReaction(friday, robinson, bus, actionService));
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
      movementService.move(robinson, shore);
    } catch (Exception e) {
      System.err.println(e.toString());
      return;
    }

    actionService.shout(robinson);
    actionService.gesture(robinson, friday, Gesture.TURN_BACK);

    fightService.fight(
        new Fighter(robinson, robinson.getInventory().peek(Rifle.class).stock()),
        new Fighter(bandit1, null),
        FightMode.KNOCKOUT);

    fightService.fight(
        new Fighter(robinson, robinson.getInventory().peek(Rifle.class)),
        new Fighter(bandit2, bandit2.getInventory().peek(Bow.class)),
        FightMode.DEATH);

    actionService.gesture(robinson, friday, Gesture.CALL_BACK);
    actionService.gesture(robinson, friday, Gesture.CALM);
  }
}
