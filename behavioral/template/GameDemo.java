package behavioral.template;

/**
 * Template Method Pattern - Game Example
 * 
 * Demonstrates template method for game development where the game loop
 * is fixed but game-specific logic varies.
 */

// ============================================================================
// ABSTRACT CLASS
// ============================================================================

/**
 * Abstract Game class with template method
 */
abstract class Game {
    private int currentPlayers;

    /**
     * Template Method - defines game flow
     * Final to prevent subclasses from changing the game structure
     */
    public final void play(int numberOfPlayers) {
        this.currentPlayers = numberOfPlayers;

        initialize();
        startPlay();

        while (!isGameOver()) {
            makePlay(getCurrentPlayer());
            if (shouldDisplayScore()) {
                displayScore();
            }
        }

        endPlay();
        announceWinner();
    }

    // Primitive operations - must be implemented
    protected abstract void initialize();

    protected abstract void startPlay();

    protected abstract void makePlay(int player);

    protected abstract boolean isGameOver();

    protected abstract void endPlay();

    protected abstract void announceWinner();

    // Hook methods - optional to override
    protected boolean shouldDisplayScore() {
        return false;
    }

    protected void displayScore() {
        // Default implementation - can be overridden
    }

    protected int getCurrentPlayer() {
        return 1; // Default implementation
    }

    protected int getNumberOfPlayers() {
        return currentPlayers;
    }
}

// ============================================================================
// CONCRETE CLASSES
// ============================================================================

/**
 * Chess Game
 */
class Chess extends Game {
    private int moves;

    @Override
    protected void initialize() {
        System.out.println("♟️  Chess Game Initialized");
        System.out.println("♟️  Setting up chess board with pieces");
        moves = 0;
    }

    @Override
    protected void startPlay() {
        System.out.println("♟️  Game Started - White moves first");
    }

    @Override
    protected void makePlay(int player) {
        moves++;
        System.out.println("♟️  Move " + moves + ": Player " + player + " makes a move");
    }

    @Override
    protected boolean isGameOver() {
        return moves >= 6; // Simplified for demo
    }

    @Override
    protected void endPlay() {
        System.out.println("♟️  Game Ended - Checkmate!");
    }

    @Override
    protected void announceWinner() {
        System.out.println("♟️  Winner: Player " + (moves % 2 == 0 ? 2 : 1));
    }

    @Override
    protected int getCurrentPlayer() {
        return (moves % 2) + 1;
    }
}

/**
 * Monopoly Game
 */
class Monopoly extends Game {
    private int rounds;
    private int[] scores;

    @Override
    protected void initialize() {
        System.out.println("🎲 Monopoly Game Initialized");
        System.out.println("🎲 Distributing money to " + getNumberOfPlayers() + " players");
        rounds = 0;
        scores = new int[getNumberOfPlayers()];
        for (int i = 0; i < scores.length; i++) {
            scores[i] = 1500; // Starting money
        }
    }

    @Override
    protected void startPlay() {
        System.out.println("🎲 Game Started - Roll the dice!");
    }

    @Override
    protected void makePlay(int player) {
        rounds++;
        int earnings = (int) (Math.random() * 200);
        scores[player - 1] += earnings;
        System.out.println("🎲 Round " + rounds + ": Player " + player +
                " earned $" + earnings);
    }

    @Override
    protected boolean isGameOver() {
        return rounds >= 10; // Simplified for demo
    }

    @Override
    protected void endPlay() {
        System.out.println("🎲 Game Ended - Final scores calculated");
    }

    @Override
    protected void announceWinner() {
        int maxScore = 0;
        int winner = 1;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > maxScore) {
                maxScore = scores[i];
                winner = i + 1;
            }
        }
        System.out.println("🎲 Winner: Player " + winner + " with $" + maxScore);
    }

    @Override
    protected boolean shouldDisplayScore() {
        return rounds % 3 == 0; // Display every 3 rounds
    }

    @Override
    protected void displayScore() {
        System.out.println("💰 Current Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("   Player " + (i + 1) + ": $" + scores[i]);
        }
    }

    @Override
    protected int getCurrentPlayer() {
        return (rounds % getNumberOfPlayers()) + 1;
    }
}

/**
 * Tic Tac Toe Game
 */
class TicTacToe extends Game {
    private int moves;

    @Override
    protected void initialize() {
        System.out.println("❌⭕ Tic Tac Toe Initialized");
        System.out.println("❌⭕ Setting up 3x3 board");
        moves = 0;
    }

    @Override
    protected void startPlay() {
        System.out.println("❌⭕ Game Started - X goes first");
    }

    @Override
    protected void makePlay(int player) {
        moves++;
        String symbol = player == 1 ? "X" : "O";
        System.out.println("❌⭕ Move " + moves + ": Player " + player +
                " (" + symbol + ") places mark");
    }

    @Override
    protected boolean isGameOver() {
        return moves >= 5; // Simplified for demo
    }

    @Override
    protected void endPlay() {
        System.out.println("❌⭕ Game Ended");
    }

    @Override
    protected void announceWinner() {
        if (moves % 2 == 1) {
            System.out.println("❌⭕ Winner: Player 1 (X)");
        } else {
            System.out.println("❌⭕ It's a draw!");
        }
    }

    @Override
    protected int getCurrentPlayer() {
        return (moves % 2) + 1;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class GameDemo {

    public static void main(String[] args) {
        System.out.println("=== Template Method Pattern Demo - Game Development ===\n");

        // Example 1: Playing Chess
        System.out.println("--- Example 1: Chess Game ---\n");
        Game chess = new Chess();
        chess.play(2);

        // Example 2: Playing Monopoly
        System.out.println("\n--- Example 2: Monopoly Game ---\n");
        Game monopoly = new Monopoly();
        monopoly.play(4);

        // Example 3: Playing Tic Tac Toe
        System.out.println("\n--- Example 3: Tic Tac Toe ---\n");
        Game ticTacToe = new TicTacToe();
        ticTacToe.play(2);

        // Example 4: Game Tournament
        System.out.println("\n--- Example 4: Game Tournament ---\n");

        Game[] games = {
                new Chess(),
                new Monopoly(),
                new TicTacToe()
        };

        String[] gameNames = { "Chess", "Monopoly", "Tic Tac Toe" };
        int[] players = { 2, 3, 2 };

        for (int i = 0; i < games.length; i++) {
            System.out.println("🏆 Tournament Round " + (i + 1) + ": " + gameNames[i]);
            System.out.println("─".repeat(50));
            games[i].play(players[i]);
            System.out.println();
        }

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Template Method pattern defines a fixed game loop");
        System.out.println("   (initialize → start → play loop → end → announce winner)");
        System.out.println("   while each game implements its own specific logic.");
        System.out.println("   Hooks like shouldDisplayScore() provide optional customization!");
    }
}
