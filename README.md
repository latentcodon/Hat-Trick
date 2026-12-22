# Hat Trick

How much can one reroll rule change a race across 13 spaces?

![Example roll advancing a token from 6 to 8](figure.svg)

A group of statistics students designed the game and made the original theoretical predictions. I was the sole developer. I built the game and simulator and ran more than a billion games in one batch. The gap between the predicted and simulated outcomes prompted a revision of the formulas. This public version includes a reproducible simulation and an independent exact calculation.

## Rules

A token starts at 6 on the interval from 0 to 12. Each turn, both players roll a standard six-sided die. The dealer rerolls every 3 until a different face appears. Add the dealer’s roll and subtract the player’s roll. Reaching or crossing 12 gives the dealer the win. Reaching or crossing 0 gives the player the win.

## Try it

- Open `index.html` for individual rolls and batches of 1,000. Toggle **Dealer rerolls 3** to compare with fair dice. Changing the rule clears the tally.
- Run `java HatTrick.java 1000000 2026` with JDK 17+ for a reproducible batch. The arguments give the trial count and seed. Add `fair` as the last argument to remove the reroll.
- Run `python3 probability.py` for the exact calculation. Only the Python standard library is required.

## Why the dealer wins about 55.57% of games

Each turn has 30 equally likely pairs of final rolls. Each of the 11 interior positions has a probability of reaching the dealer’s end first. That probability equals the average of the 30 successor probabilities, with 0 and 1 as boundary values. The Python calculation solves all 11 equations with rational arithmetic and substitutes the results back into every equation.

The exact dealer win probability from the center is **149335895352805 / 268735661815867**, or **55.5698095%**. With two ordinary dice, symmetry gives 50%.
