import java.util.Comparator;
class EntityVictoryPointSorter implements Comparator<Entity> {
	@Override
	public int compare(Entity o1, Entity o2) {
		return o1.victoryPoints - o2.victoryPoints;
	}
}