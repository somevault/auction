# Project "Auction"
## The Game
Assume that there is an integer amount `p` of ***parties***, each having a certain amount `r` of ***resources***, competing to win an integer amount `n` of partial goals, also called ***objectives***.

While I can think of alternatives to some rules, these are the most basic rules that "make the game what it is":
- **Parties can spend resources on objectives.** Each party can spend an arbitrary, non-negative amount of resources on each objective. The sum of all resources a party has spent cannot be greater than the total amount of resources given to it at the beginning of the game.
- **The party that has spent the most resources on an objective "wins" it.** For each objective, a ***victory point*** is granted to whichever party has spent the largest absolute amount of resources on that particular objective.
- **All parties act at the same time**. No party knows what the other will be doing.

The following rules could reasonably differ between variations of the game (I hope to one day test strategies for each combination of these):

- **Who wins the game?**
    - The party with the most vitory points wins the game.
        - In case of a tie, the victory is divided equally between all winners.
        - In case of a tie, another game is played with only the previous winners to determine the final winner.
    - There is no singular winner: Each party's score equals the amount of victory points they could acquire.
- **How are resources distributed at the start of the game?**
    - Constant: Each party has the same number of resources.
    - Randomly: Results here will differ depending on what probability distribution is used.
- **Do parties know how many resources are at the other parties' disposal?**
    - No.
    - Yes.
    - They can estimate roughly, but uncertainty/randomness is involved.
    - They can estimate and, if they so desire, spend resources to make that estimate more accurate. Intuitively, the higher the amount of resources spent here, the lower the amount of resources left to spend on actually winning the objectives.
- **How many parties and objectives are there?** These are just the values of `p` and `n`, those can be tweaked easily.
- **What is the objectives' value?**
    - All objectives are worth the same amount of victory points.
    - Each objective grants a different amount of victory points when won. Results here will differ depending on what probability distribution is used.
- **Is resource distribution continuous or discrete?** Currently, it is continuous; perhaps results would change if `r` needed to be an integer.

### Now here is the question:
Which strategies of dividing resources among the objectives provide the best results, and which other strategies are they likely to score particularily well/badly against?

Of course results are going depend on the exact set of rules, but I find it worthwile to get at least some results for all of these variations.

So how could I get those results? Well...

## The Simulation
An ***entity*** contains a strategy it will use in a match and a ***score*** that describes how well it has done so far. A ***world*** contains a collection of entities. Each ***day***, there will be one match played for each possible matchup (i.e. combination) of all the entities in a world.
> This means that the number of matches played per day is `k choose p`, with `k` being the number of entities in the world.

At the end of a day, if enabled, entities are ordered by their score. The entities at the top of this ranking are duplicated, while those at the bottom are deleted, so that the total number of entities in the world stays constant. This feature is called ***selection***.

At this point, we could create a world, populate it with some entities with different strategies, see how they do, and call it a day. And indeed, this would work: Out of all the strategies we have programmed, we could find out whether there is one that tends to wipe out other strategies (or whether there will be some kind of equilibrium), and in what situations entities using this strategy tend to survive (since this also depends on what other strategies are common in the world).

However, in doing so we would run the risk that the "best" strategy is actually one we haven't thought of. To address this, there is another feature, called ***evolution***: At the end of a day, after selection has been completed, entities that hold a strategy which supports evolution will see that strategy slightly change. Note that even when two different entities are using the same strategy, their respective strategies are likely to evolve differently, since those changes are random (or at least, that is the idea - what a strategy actually does during evolution depends on the strategy itself).

## Style Guidelines
### Common
...
### Java
- Classes that are an implementation of `StaticStrategy`, `EvolvingStrategy`, or `Rng` must have their name start with the name of the corresponding base class, followed by an underscore, followed by the name of the implementation, such as `Strategy_Random` (actually, I should probably make it `StaticStrategy_Random`)
- Functions with side effects must have their name end in an underscore, such as `swap_()`.
    - Exceptions are:
        - Printing to and reading from the console.
### C++
- For now, auctionProject.cpp should be the only .cpp file in the project. All other functionality should be defined directly in the included headers.
- Currently, snake_case is used for namespaces, PascalCase for classes/structs, camelCase for variables and functions, and UPPER_CASE for constants and macros.
    - Consider using snake_case for files, variables and functions.
- The `const` keyword should always follow its type, such as `char const *const string;`.

## To Do
- Features:
    - [C++] functional parity with Java version
    - Games with more than 2 parties (how would statistics be handled?)
- Style:
    - Decide: Should a similar style rule for side effects apply to the C++ source code (const functions?)?