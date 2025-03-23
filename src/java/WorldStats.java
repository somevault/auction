import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class WorldStats {
	// This Map will contain multiples - for each strategy, it lists ALL the games in which some party played that strategy.
	// The entries are only references anyway.
	private HashMap<Class<? extends Strategy>, Set<GameStats>> relevantGamesPerStrategy = new HashMap<>();
	// Index 0 = Duplicated, 1 = Killed
	private HashMap<Class<? extends Strategy>, int[]> dailyDuplicationsAndKills = new HashMap<>();

	public void addGame_(GameStats gameStats) {
		for(Entity party : gameStats.parties) {
			if(!relevantGamesPerStrategy.containsKey(party.strategy.getClass()))
				relevantGamesPerStrategy.put(party.strategy.getClass(), new HashSet<>());
			
			relevantGamesPerStrategy.get(party.strategy.getClass()).add(gameStats);
		}
	}

	public Set<Class<? extends Strategy>> getPlayedStrategies() {
		return new HashSet<>(relevantGamesPerStrategy.keySet());
	}

	public Set<GameStats> getRelevantGames(Class<? extends Strategy> clazz) {
		return relevantGamesPerStrategy.get(clazz);
	}

	public Set<Entity> getRelevantEntities(Class<? extends Strategy> clazz) {
		Set<Entity> ret = new HashSet<>();
		for(GameStats game : getRelevantGames(clazz)) {
			for(Entity party : game.parties) {
				if(party.strategy.getClass().equals(clazz)) ret.add(party);
			}
		}
		return ret;
	}

	public void printAllStratsInfo() {
		for(Class<? extends Strategy> clazz : getPlayedStrategies()) {
			System.out.println("Statistics for Strategy " + clazz.getName() + ":");
			new StrategyStats(getRelevantEntities(clazz), true).print();
			System.out.println();
		}
	}

	public void printAllComparisons() {
		ArrayList<Class<? extends Strategy>> list = new ArrayList<>(getPlayedStrategies());
		for(int i = 0; i < list.size(); i++) {
			for(int j = i; j < list.size(); j++) {
				printComparison(list.get(i), list.get(j));
			}
		}
	}

	public void printComparison(Class<? extends Strategy> strat1class, Class<? extends Strategy> strat2class) {
		if(strat1class.equals(strat2class)) return;
		final String strat1name = strat1class.getName(), strat2name = strat2class.getName();
		System.out.println("Comparing strategies: " + strat1name + " with " + strat2name);
		Set<GameStats> strat1set = relevantGamesPerStrategy.get(strat1class), strat2set = relevantGamesPerStrategy.get(strat2class);
		System.out.println(strat1name + " has been used in " + strat1set.size() + " games.");
		System.out.println(strat2name + " has been used in " + strat2set.size() + " games.");

		int strat1score = 0, strat2score = 0;
		int intersectionSize = 0;
		Iterator<GameStats> iter = strat1set.iterator();
		while(iter.hasNext()) {
			GameStats entry = iter.next();
			if(strat2set.contains(entry)) {
				intersectionSize++;
				strat1score += entry.getScoreSum(strat1class);
				strat2score += entry.getScoreSum(strat2class);
			}
		}
		System.out.println("They have played " + intersectionSize + " games against each other.");
		System.out.println(strat1name + " has gotten " + strat1score + " victory points in those games.");
		System.out.println(strat2name + " has gotten " + strat2score + " victory points in those games.");
		System.out.println();
	}

	public void duplicatedAnother_(Class<? extends Strategy> clazz) {
		if(!dailyDuplicationsAndKills.containsKey(clazz))
			dailyDuplicationsAndKills.put(clazz, new int[]{1, 0});
		else dailyDuplicationsAndKills.get(clazz)[0]++;
	}

	public void killedAnother_(Class<? extends Strategy> clazz) {
		if(!dailyDuplicationsAndKills.containsKey(clazz))
			dailyDuplicationsAndKills.put(clazz, new int[]{0, 1});
		else dailyDuplicationsAndKills.get(clazz)[1]++;
	}

	public void newDay_() { // Might save all of these HashMaps in an Array with the day as the index, but at the moment, this is not necessary.
		relevantGamesPerStrategy = new HashMap<>();
		dailyDuplicationsAndKills = new HashMap<>();
	}

	public int getAmountDuplicated(Class<? extends Strategy> clazz) {
		int[] ar = dailyDuplicationsAndKills.get(clazz);
		if(ar == null) return 0;
		return dailyDuplicationsAndKills.get(clazz)[0];
	}

	public int getAmountKilled(Class<? extends Strategy> clazz) {
		int[] ar = dailyDuplicationsAndKills.get(clazz);
		if(ar == null) return 0;
		return dailyDuplicationsAndKills.get(clazz)[1];
	}

	public void printAmountDuplicatedAndKilled(Class<? extends Strategy> clazz) {
		System.out.println("Strategy " + clazz.getName() + ": Duplicated " + getAmountDuplicated(clazz) + ", killed " + getAmountKilled(clazz));
	}
}