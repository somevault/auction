// A world can generate many games, holds many entities, can evolve them.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Scanner;

public class World {
	final int numberOfEntities;
	final double stability; // Determines the minimum proportion of entities that will neither duplicate nor die at the end of a day. From 0 to 1.
	final boolean doEvolution;
	final boolean forceEvolveStrategies; // If this is true, the world will throw an error if it encounters a Strategy that is not an EvolvingStrategy

	final boolean dailyDebug;
	final boolean gameDebug;

	final GameCreationParameters gameCreator;

	ArrayList<Entity> currentEntities;
	WorldStats worldStats;

	public void runDays_(int numOfDays) {
		for(int day = 0; day < numOfDays; day++) {
			for(int i = 0; i < numberOfEntities; i++) {
				for(int j = i+1; j < numberOfEntities; j++) {
					ArrayList<Entity> parties = new ArrayList<>();
					parties.add(currentEntities.get(i));
					parties.add(currentEntities.get(j));
					Game game = new Game(gameCreator, parties, gameDebug);
					worldStats.addGame_(game.evaluate_());
				}
			}

			this.sortEntities_();
			if(dailyDebug && (day == numOfDays -1)) { // Only final day
				for(int i = 0; i < numberOfEntities; i++) {
					Entity e = currentEntities.get(i);
					System.out.println("Entity #" + i + " has " + e.victoryPoints + " victory points with strategy " + e.strategy.getName());
					e.strategy.printInfo();
				}
				System.out.println();
				// worldStats.printAllStratsInfo();
				// worldStats.printAllComparisons();
			}
			if(doEvolution) evolveEntities_();
			for(Class<? extends Strategy> clazz : worldStats.getPlayedStrategies()) {
				worldStats.printAmountDuplicatedAndKilled(clazz);
			}
			System.out.println();
            for (Entity currentEntity : currentEntities) currentEntity.victoryPoints = 0;
			worldStats.newDay_();
		}
		System.out.println("Do you want to continue? Type a number of days.");
		Scanner obj = new Scanner(System.in).useLocale(Locale.US);
		int continueForDays = obj.nextInt();
		obj.close();
		runDays_(continueForDays);
	}

	private void sortEntities_() {
		Collections.sort(currentEntities, new EntityVictoryPointSorter());
	}

	private void evolveEntities_() {
		if (!doEvolution) return;
		
		this.sortEntities_();
		// Duplicate entities who did well and kill off those who didn't
		int amountToDuplicate = (int) Math.floor(((1 - stability)/2) * numberOfEntities);
		if(dailyDebug) {
			System.out.println("Killing and duplicating " + amountToDuplicate + " entities.");
		}
		for(int i = 0; i < amountToDuplicate; i++) { // Weakest entity is at index 0
			// ( Overwrite weak entities with strong ones )
			worldStats.duplicatedAnother_(currentEntities.get(numberOfEntities-i-1).strategy.getClass());
			worldStats.killedAnother_(currentEntities.get(i).strategy.getClass());

			currentEntities.set(i, currentEntities.get(numberOfEntities-i-1).reproduce());
		}
		// Evolve all entities
		for(int i = 0; i < numberOfEntities; i++) {
			Strategy strategy = currentEntities.get(i).strategy;
			if(!EvolvingStrategy.class.isAssignableFrom(strategy.getClass())) {
				if(forceEvolveStrategies) {
					System.out.println("ERROR: Trying to evolve a strategy that does not inherit from EvolvingStrategy!");
					System.out.println("(try disabling forceEvolution)");
					System.exit(-1);
				}
				return;
			}
			((EvolvingStrategy)strategy).evolve_(); // It's all only references anyway
		}
	}

	public World(ArrayList<Entity> entities, double stability, boolean forceEvolution, boolean dailyDebug, boolean gameDebug,GameCreationParameters gameCreator) {
		this.worldStats = new WorldStats();
		
		this.currentEntities = entities;

		this.numberOfEntities = entities.size();
		this.stability = stability;

		if (stability == 1.0) doEvolution = false; else doEvolution = true;

		this.forceEvolveStrategies = forceEvolution;

		this.dailyDebug = dailyDebug;

		this.gameDebug = gameDebug;

		this.gameCreator = gameCreator;
	}
}