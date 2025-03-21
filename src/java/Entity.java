public class Entity {
	public final Strategy strategy;
	public int victoryPoints = 0;

	public Entity(Strategy strategy) {
		this.strategy = strategy;
	}

	public Entity reproduce() {
		try {
			return new Entity(strategy.reproduce());
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(-1);
			return null;
		}
	}
}