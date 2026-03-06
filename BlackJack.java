public class BlackJack {
    public static void main(String[] args) {

        System.out.println();
        Deck Deck = new Deck();
        Deck.Shuffle();
        BJ_Bot Bot = new BJ_Bot();
        BJ_Player Player = new BJ_Player();

        System.out.println("Welcome to Blackjack! Try to get a better score than the House without Bustting!");
        System.out.println("0 shows your hand");
        System.out.println("1 is Hit");
        System.out.println("2 is Stand");
        System.out.println("3 is Surrender");
        System.out.println("The House will only Stand above 17 so be careful!");
        System.out.println();

        Player.Hit(Deck.Deal());
        System.out.println();
        int[] Temp = Deck.Deal();
        Bot.Hit(Temp);
        System.out.println();
        Player.Hit(Deck.Deal());
        System.out.println();
        for (int X=0;X<1;){//loop will end if player stands or busts.
            
            for (int Y=0;Y<1;){//loop for player's turn.
                int Action = Player.Turn();
                if (Action==0){//Loop.
                    if (Player.Action==0){
                        System.out.println();
                        System.out.println("Your opponent has:");
                        Bot.Show(Temp);
                    }
                    Y=0;
                }
                else if (Action==1){//Hit
                    System.out.println();
                    System.out.println("You Hit!");
                    Player.Hit(Deck.Deal());
                    Y=1;//end turn loop
                }
                else if (Action==2){//Stand
                    System.out.println();
                    System.out.println("You Stand!");
                    X=1;//end game loop
                    Y=1;//end turn loop
                }
                else if (Action==3){//Surrender
                    System.out.println();
                    System.out.println("You Self-Bust!");
                    Player.Bust=1;
                    Y=1;//end turn loop
                    X=1;//end game loop
                }
                }

            for (int Y=0;Y<1;){//Loop for checking player status after every turn.
                int Status = Player.Status();
                if (Status==0){//busted
                    System.out.println();
                    System.out.println("Game over! You busted with a score of " + Player.Score);
                    Y=1;
                    X=1;
                }
                else if (Status==-2){//error
                    System.out.println();
                    System.out.println("An error has occured. Terminating.");
                    Y=1;
                    X=1;
                    Player.Bust=1;
                }
                else if (Status==-1){//saved by an ace
                    System.out.println();
                    System.out.println("Ace Revalued! Your score is now " + Player.Score);
                    Y=0;//loop
                }
                else {//player is still in the game
                    System.out.println();
                    System.out.println("Your score is currently " + Player.Score);
                    Y=1;// exit loop
            }

        }
        
            System.out.println();
        }

        if (Player.Bust==0){//if player is still in the game the bot takes its turn.

            Bot.Hit(Deck.Deal());
            System.out.println("The House is at " + Bot.Score);
            System.out.println();

            for (int X=0;X<1;){//Loop will end when bot stands or busts.
        
                int Status = Bot.Status();
                if (Status==-2){
                    System.out.println("An error has occured. Terminating.");
                    X=1;
                    Bot.Bust=1;
                }
                else if (Status==-1){
                    System.out.println("Bot Ace Revalued! Bot score is now " + Bot.Score);
                }
                else if (Status==0){
                    System.out.println("Congratulations! The House busted with a score of " + Bot.Score);
                    X=1;
                }
                else if (Status==1){
                    System.out.println("The House Hits!");
                    System.out.println("The House is at " + Bot.Score);
                    Bot.Hit(Deck.Deal());
                }
                else if (Status==2){
                    System.out.println("The House Stands with a score of " + Bot.Score);
                    X=1;
                }
                System.out.println();
            }
            
            if (Bot.Bust==1){
                System.out.println("You win with a score of " + Player.Score);
            }
            else if (Bot.Score>Player.Score){
                System.out.println("Game over! The House wins with a score of " + Bot.Score);
                System.out.println("Your score was " + Player.Score);
            }
            else if (Bot.Score<Player.Score){
                System.out.println("Congratulations! You win with a score of " + Player.Score);
                System.out.println("The House's score was " + Bot.Score);
            }
            else if (Bot.Score==Player.Score){
                System.out.println("It's a tie! The House wins with a score of " + Player.Score);
            }
            System.out.println();
        }
    }
}