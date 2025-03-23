// Main class - user input etc

import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Scanner;

public class AuctionProject {

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in).useLocale(Locale.US);

		System.out.println("Creating a new world...");

		System.out.println("Do you want to enable evolution, i.e. kill off weak entities after each day and duplicate strong ones? [y/n]");
		boolean evolution = !obj.nextLine().startsWith("n");
		if(evolution) System.out.println("Evolution is ACTIVATED.");
		else System.out.println("Evolution is DEACTIVATED.");
		System.out.println();

		double stability = 1.0;
		boolean forceEvo = false;
		if(evolution) {
			System.out.println("What should the world's stability be?");
			System.out.println("The stability is the minimum share of entities that is not killed nor duplicated at the end of a day.");
			System.out.println("Setting the stability to 1 has the same effect as turning off evolution entirely.");
			System.out.println("Enter a decimal number between 0 and 1 (inclusive).");
			stability = obj.nextDouble(); obj.nextLine();
			System.out.println("The world's stability is " + stability + ".");
			System.out.println();

			System.out.println("Should all entities be forced to evolve their strategies after each day? (not recommended)");
			System.out.println("WARNING: The program will crash should it encounter a strategy that does not support evolution!");
			System.out.println("Strategies that do support evolution will evolve either way.");
			forceEvo = obj.nextLine().startsWith("y");
			if(forceEvo) System.out.println("Evolution of all strategies is asserted.");
			else System.out.println("Evolution of all startegies is not asserted.");
			System.out.println();
		}

		System.out.println("Should detailed debug info for each day be provided? (recommended) [y/n]");
		boolean dailyDebug = !obj.nextLine().startsWith("n");
		if(dailyDebug) System.out.println("Daily debug info will be provided.");
		else System.out.println("Daily debug info will not be provided.");
		System.out.println();

		System.out.println("Should detailed debug info for each game be provided? (not recommended) [y/n]");
		boolean gameDebug = obj.nextLine().startsWith("y");
		if(gameDebug) System.out.println("Debug info for each game will be provided.");
		else System.out.println("Debug info for each game will not be provided.");
		System.out.println();

		System.out.println("How many objectives should each game have?");
		int numOfObjectives = obj.nextInt(); obj.nextLine();
		System.out.println("There will be " + numOfObjectives + " objectives per game.");
		System.out.println();

		System.out.println("How many entities should fight in a game?");
		int numOfParties = obj.nextInt(); obj.nextLine();
		System.out.println("Each game will have " + numOfParties + " players.");
		System.out.println();

		System.out.println("Should the games be winner-take-all games? [y/n]");
		System.out.println("In a winner-take-all game, the winning entity receives 2 victory points, the losing entity receives none."+
			"In case of a tie, both entities will receive 1 victory point.");
		System.out.println("In a game that is not winner-take-all, each entity will receive a number of victory points equal to the amount of objectives"+
			"they could achieve uring the game.");
		boolean winnerTakeAll = obj.nextLine().startsWith("y");
		if(winnerTakeAll) System.out.println("Games are winner-take-all.");
		else System.out.println("Games are not winner-take-all.");
		System.out.println();

		GameCreationParameters gameCreationParams = new GameCreationParameters(numOfObjectives, numOfParties, createRng(obj), winnerTakeAll);

		ArrayList<Entity> entities = new ArrayList<>();
		System.out.println("Almost done! Let's now define how many entities should be in the world and what their strategies should be.");
		System.out.println("WARNING! Time complexity is O(n²), with n being the total number of entities!");

		for(int i = 0; i < Registry.getStrategyNames().length; i++) {
			System.out.println("How many entities should play the strategy " + Registry.getStrategyName(i) + "?");
			addEntities(entities, Registry.getStrategy(i), obj.nextInt(), gameCreationParams); obj.nextLine();
		}
		
		World world = new World(entities, stability, forceEvo, dailyDebug, gameDebug, gameCreationParams);

		System.out.println("During a day, every entity plays one game against every other entity.");
		System.out.println("At the end of a day, entities who did well will be duplicated and those who didn't will be erased.");
		System.out.println("How many days should be simulated?");
		int numOfDays = obj.nextInt(); obj.nextLine();
		
		obj.close();
		world.runDays_(numOfDays);
	}

	private static void addEntities(Collection<Entity> collection, Class<? extends Strategy> clazz, int amount, GameCreationParameters gcp) {
		for(int i = 0; i < amount; i++) {
			try {
				collection.add(new Entity(clazz.getDeclaredConstructor(GameCreationParameters.class).newInstance(gcp)));
			} catch (Exception e) {
				e.printStackTrace();
				System.exit(-1);
			}
		}
	}

	private static Rng createRng(Scanner obj) {
		System.out.println("How should resources be distributed each game?");
		for(int i = 0; i < Registry.getRngNames().length; i++) {
			System.out.println("Enter [" + i + "] to choose " + Registry.getRngName(i));
		}
		int choice = obj.nextInt(); obj.nextLine();
		Class<? extends Rng> clazz = Registry.getRng(choice);
		System.out.println("You chose " + clazz.getName());
		try {
			return clazz.getDeclaredConstructor(Scanner.class).newInstance(obj);
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(-1);
			return null; // To satisfy the compiler
		}
	}
}