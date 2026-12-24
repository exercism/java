import io.reactivex.rxjava3.core.Observable;

public class SaveTheCow {

    Observable<State> play(String word, Observable<Character> guesses) {
        return guesses.scan(new State("_".repeat(word.length()), Outcome.ONGOING, 9),
                (state, guess) -> {
                    if (state.outcome() == Outcome.WIN) {
                        throw new GameAlreadyFinishedException("cannot guess after the game is won");
                    }
                    if (state.outcome() == Outcome.LOSS) {
                        throw new GameAlreadyFinishedException("cannot guess after the game is lost");
                    }

                    String mask = state.maskedWord();
                    if (mask.length() != word.length()) {
                        throw new IllegalStateException("mask and word must have same length");
                    }

                    StringBuilder newMaskBuilder = new StringBuilder(mask);
                    boolean foundGuess = false;
                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == guess && newMaskBuilder.charAt(i) == '_') {
                            newMaskBuilder.setCharAt(i, guess);
                            foundGuess = true;
                        }
                    }

                    String newMask = newMaskBuilder.toString();
                    if (foundGuess) {
                        return new State(newMask, (newMask.equals(word) ? Outcome.WIN : Outcome.ONGOING),
                                state.wrongGuessesRemaining());
                    }

                    if (state.wrongGuessesRemaining() > 0) {
                        return new State(mask, Outcome.ONGOING, state.wrongGuessesRemaining() - 1);
                    }
                    return new State(mask, Outcome.LOSS, 0);
                });
    }
}
