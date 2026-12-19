

import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);

      // reset per-turn movement delta
      px = 0;
      py = 0;

      // --- YOUR HALF: Basic movement, trap check on landing, and help ---
      if (input.equals("right") || input.equals("r"))
      {
        px = m;
        score += game.movePlayer(px, py);
        if (game.isTrap(px, py))
        {
          score += game.springTrap(px, py);
        }
      }
      else if (input.equals("left") || input.equals("l"))
      {
        px = -m;
        score += game.movePlayer(px, py);
        if (game.isTrap(px, py))
        {
          score += game.springTrap(px, py);
        }
      }
      else if (input.equals("up") || input.equals("u"))
      {
        py = -m;
        score += game.movePlayer(px, py);
        if (game.isTrap(px, py))
        {
          score += game.springTrap(px, py);
        }
      }
      else if (input.equals("down") || input.equals("d"))
      {
        py = m;
        score += game.movePlayer(px, py);
        if (game.isTrap(px, py))
        {
          score += game.springTrap(px, py);
        }
      }
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Valid commands: right (r), left (l), up (u), down (d), "
            + "jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd), "
            + "pickup (p), replay, quit (q), help (?)");
      }

      // --- PARTNER'S HALF: jump / jr / jumpleft / jl / jumpup / ju / jumpdown / jd,
      //     pickup / p, replay, quit / q ---

            // Jump right
      else if (input.equals("jump") || input.equals("jr"))
      {
        px = 2 * m;
        score += game.movePlayer(px, py);
      }

      // Jump left
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        px = -2 * m;
        score += game.movePlayer(px, py);
      }

      // Jump up
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        py = -2 * m;
        score += game.movePlayer(px, py);
      }

      // Jump down
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        py = 2 * m;
        score += game.movePlayer(px, py);
      }

      // Pick up prize
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }

      // Replay game
      else if (input.equals("replay"))
      {
        int steps = game.getSteps();
        score += game.replay();

        System.out.println("score=" + score);
        System.out.println("steps=" + steps);

        score = 0;
      }

      // Quit game
      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }

      /* uncomment when user quits */
      // play = false;
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
```
