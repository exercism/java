/**
 * Exception thrown when a game has already finished.
 *
 * NOTE: There is no need to change this file and is treated as read only by the Exercism test runners.
 */
public class GameAlreadyFinishedException extends RuntimeException {
    public GameAlreadyFinishedException(String message) {
        super(message);
    }
}
