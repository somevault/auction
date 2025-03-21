// Provides useful statistics on how well a collection of entities have done.
// Intended use: With entities that use the same strategy.
// Statistics on how well a collection of entities did against a particular type of strategy can be found in WorldStats.printComparison()

import java.util.Collection;
import java.util.Iterator;

public class StrategyStats {
	private int numOfEntities = 0;
	private double avg;
	private Double stdDerivation = null;

	public int getNumOfEntities() {return numOfEntities;}
	public double getAvg() {return avg;}
	public double getStandardDerivation() {return stdDerivation;}

	public StrategyStats(Collection<Entity> entities, boolean calculateStandardDerivation) {
		numOfEntities = entities.size();
		Iterator<Entity> iter = entities.iterator();
		double sum = 0;
		while(iter.hasNext()) {
			Entity entity = iter.next();
			sum += entity.victoryPoints;
		}
		avg = sum / numOfEntities;

		if(calculateStandardDerivation) {
			Iterator<Entity> iter2 = entities.iterator();
			double variance = 0;
			while(iter2.hasNext()) {
				Entity entity = iter2.next();
				double difference = entity.victoryPoints - avg;
				variance += (difference)*(difference);
			}
			stdDerivation = Math.sqrt(variance);
		}
	}

	public void print() {
		System.out.println(numOfEntities + " entities played this strategy.");
		System.out.println("They reached an average score of " + avg + ".");
		if(stdDerivation != null) System.out.println("The standard derivation is " + stdDerivation + ".");
	}
}