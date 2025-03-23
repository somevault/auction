// What is passed to the constructor of a Game.
class PreCreationGameParameters {
	// ...
};

/* Sometimes randomness is involved when creating a game.
This class bundles everything known about a game after that randomness has been applied, such as the value of each objective.
We could possibly just include these in the Game class and pass the corresponding Game to a Strategy's distributeResources function,
but that would require us to make everything a Strategy is not supposed to know about its Game (such as its opponent's resources) private. */
class PostCreationGameParameters {
	// ...
};
