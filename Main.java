/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The Main class is the entry point of the program. It creates a Game and starts it.
 */
public class Main {

    /**
     * Starts the Candy Courier game.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }
}
