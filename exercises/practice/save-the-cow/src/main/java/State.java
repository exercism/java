/**
 * Represents the state of the game.
 * <p>
 * NOTE: There is no need to change this file and is treated as read only by the Exercism test runners.
 *
 * @param maskedWord            represents the word that is being guessed with underscores for unguessed letters
 * @param outcome               the outcome of the game
 * @param wrongGuessesRemaining the number of incorrect guesses that can still be made
 */
record State(String maskedWord, Outcome outcome, int wrongGuessesRemaining) {
}
