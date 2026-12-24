import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.observers.TestObserver;
import io.reactivex.rxjava3.subjects.PublishSubject;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SaveTheCowTest {

    @Test
    @DisplayName("Initially 9 failures are allowed and no letters are guessed")
    public void initially9FailuresAreAllowedAndNoLettersAreGuessed() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "____",
                Outcome.ONGOING,
                9
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("After 10 failures the game is over")
    public void after10FailuresTheGameIsOver() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('a');
            guesses.onNext('b');
            guesses.onNext('c');
            guesses.onNext('d');
            guesses.onNext('e');
            guesses.onNext('f');
            guesses.onNext('g');
            guesses.onNext('h');
            guesses.onNext('i');
            guesses.onNext('j');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "____",
                Outcome.LOSS,
                0
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Losing with several correct guesses")
    public void losingWithSeveralCorrectGuesses() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('t');
            guesses.onNext('o');
            guesses.onNext('a');
            guesses.onNext('b');
            guesses.onNext('c');
            guesses.onNext('d');
            guesses.onNext('e');
            guesses.onNext('f');
            guesses.onNext('g');
            guesses.onNext('h');
            guesses.onNext('i');
            guesses.onNext('j');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "_oot",
                Outcome.LOSS,
                0
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Feeding a correct letter removes underscores")
    public void feedingACorrectLetterRemovesUnderscores() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('t');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "___t",
                Outcome.ONGOING,
                9
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Feeding a correct letter twice counts as a failure")
    public void feedingACorrectLetterTwiceCountsAsAFailure() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('t');
            guesses.onNext('t');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "___t",
                Outcome.ONGOING,
                8
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Guessing a repeated letter reveals all instances")
    public void guessingARepeatedLetterRevealsAllInstances() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('t');
            guesses.onNext('t');
            guesses.onNext('o');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "_oot",
                Outcome.ONGOING,
                8
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Getting all the letters right makes for a win")
    public void gettingAllTheLettersRightMakesForAWin() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('t');
            guesses.onNext('t');
            guesses.onNext('o');
            guesses.onNext('l');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "loot",
                Outcome.WIN,
                8
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Winning on the last guess is still a win")
    public void winningOnTheLastGuessIsStillAWin() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('a');
            guesses.onNext('b');
            guesses.onNext('c');
            guesses.onNext('d');
            guesses.onNext('e');
            guesses.onNext('f');
            guesses.onNext('g');
            guesses.onNext('h');
            guesses.onNext('i');
            guesses.onNext('t');
            guesses.onNext('o');
            guesses.onNext('l');

            stateObserver.assertNoErrors();
            assertThat(stateObserver.values()).last().isEqualTo(new State(
                "loot",
                Outcome.WIN,
                0
            ));
        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Guessing after a lose is error")
    public void guessingAfterALoseIsError() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('a');
            guesses.onNext('b');
            guesses.onNext('c');
            guesses.onNext('d');
            guesses.onNext('e');
            guesses.onNext('f');
            guesses.onNext('g');
            guesses.onNext('h');
            guesses.onNext('i');
            guesses.onNext('j');
            guesses.onNext('k');

            stateObserver.assertError(error -> error instanceof GameAlreadyFinishedException
                && error.getMessage().equals("cannot guess after the game is lost"));

        } finally {
            stateObserver.dispose();
        }
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Guessing after a win is error")
    public void guessingAfterAWinIsError() {
        SaveTheCow game = new SaveTheCow();
        PublishSubject<Character> guesses = PublishSubject.create();
        Observable<State> stateObservable = game.play("loot", guesses);
        TestObserver<State> stateObserver = stateObservable.test();

        try {
            guesses.onNext('t');
            guesses.onNext('o');
            guesses.onNext('l');
            guesses.onNext('l');

            stateObserver.assertError(error -> error instanceof GameAlreadyFinishedException
                && error.getMessage().equals("cannot guess after the game is won"));

        } finally {
            stateObserver.dispose();
        }
    }

}
