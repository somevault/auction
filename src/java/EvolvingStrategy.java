import java.util.Random;

public abstract class EvolvingStrategy extends Strategy {
	protected final Random rnd;
	public EvolvingStrategy(GameCreationParameters gameParams) { // Obligatory, but can be left empty depending on the strategy
		super(gameParams);
		this.rnd = new Random();
	};

	public abstract EvolvingStrategy evolve_();

	// reproduce() is not overridden. Each EvolvingStrategy is supposed to decide for itself what information it passes on to its children.
}