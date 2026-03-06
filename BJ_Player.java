import java.util.Scanner;

public class BJ_Player {

        public static void Print(int[]X){//prints the name of the card.
        String Y;
        String Z;
//determines the suit
        if (X[0]<2){
            Z = "Spades";
        }
        else {
            if (X[0]<3){
                Z = "Clubs";
            }
            else {
                if (X[0]<4){
                    Z = "Diamonds";
                }
                else {
                    Z = "Hearts";
                }
            }
        }
//determines the value
        if (X[1]<7){//1-6
            if (X[1]<4){//1-3
                if (X[1]<2){//1
Y = "Ace";
                }
                else{//2-3
                    if (X[1]<3){//2
Y = "Two";
                    }
                    else {//3
Y = "Three";
                    }
                }
            }
            else{//4-6
                if (X[1]<5){//4
Y = "Four";
                }
                else{//5-6
                    if (X[1]<6){//5
Y = "Five";
                    }
                    else {//6
Y = "Six";
                    }
                }
            }
        }
        else {//7-13
            if (X[1]<10){//7-9
                if (X[1]<8){//7
Y = "Seven";
                }
                else{//8-9
                    if (X[1]<9){//8
Y = "Eight";
                    }
                    else {//9
Y = "Nine";
                    }
                }
            }
            else{//10-13
                if (X[1]<12){//10-11
                    if (X[1]<11){//10
Y = "Ten";
                    }
                    else {//11
Y = "Jack";
                    }
                }
                else{//12-13
                    if (X[1]<13){//12
Y = "Queen";
                    }
                    else {//13
Y = "King";
                    }
                }
            }
        }

        System.out.println(Y + " of " + Z);//may make this a return later
    } 
    //borowed from last time.

    Scanner Input= new Scanner(System.in);
    int[] Hand = new int[12];//If you have twelve cards you are guaranteed to have busted.
    int Aces = 0;
    int Score = 0;
    int Cards = 0;
    int Bust = 0;
    int Action = 0;
    public BJ_Player(){

    }
    public int Status(){
        if (Bust==1){
            return 0;
        }
        if (Score<1){//Error check
            return -2;
        }
        if (Score>21){//Busting
            if (Aces>0){//Saved by an ace
                Aces--;
                Score=Score-10;
                return -1;
            }
            else{//Bust
                Bust = 1;
                return 0;
            }
        }
        else {//Player is still in the game
            return 1;
        }
    }
    public void Hit(int[] X){//Gaining a card
        if (Bust==1){
            return;
        }
        System.out.println("You were dealt a:");
        Print(X);
        Cards++;
        if (X[1]==1){//Aces are worth 11 but must be tracked.
            Aces++;
            X[1]=11;
        }
        else if (X[1]>10){//face cards are worth 10
            X[1]=10;
        }
        Score=Score+X[1];
        Hand[Cards-1]=(X[1]+((X[0]-1)*13));
    }
    public int Turn(){
        Action = -1;//resetting action to an invalid number to start the loop.
        System.out.println();
        System.out.println("You currently have " + Cards + " cards in hand for a total of " + Score);
        try {
            Action = Integer.parseInt(Input.nextLine());
            if (Action<0){//too low
                System.out.println();
                System.out.println("Please enter a valid input");
                System.out.println("0 shows your hand");
                System.out.println("1 is hit");
                System.out.println("2 is stand");
                System.out.println("3 is surrender");
                return 0;//loop
            }
            else if (Action>3){//too high
                System.out.println();
                System.out.println("Please enter a valid input");
                System.out.println("0 shows your hand");
                System.out.println("1 is hit");
                System.out.println("2 is stand");
                System.out.println("3 is surrender");
                return 0;//loop
            }
            if (Action==0){//show hand
                System.out.println();
                System.out.println("Your hand is:");
                for (int X=0;X<Cards;){

int temp;//Modified from Deck.Deal();
int suit=1;
int[]Y=new int[2];
for (temp = Hand[X];temp>14;){
    temp=temp-13;
    suit++;
}
Y[0]=suit;
Y[1]=temp;
                    X++;
                    Print(Y);
                }
                return 0;//loop
            }
            else {//valid input
                return Action;//sent to main to be processed
            }
            
        }
        catch (Exception e){//not an integer
            System.out.println();
            System.out.println("Please enter a valid input");
            System.out.println("0 shows your hand");
            System.out.println("1 is hit");
            System.out.println("2 is stand");
            System.out.println("3 is surrender");
            return 0;//loop
        }        
    }
}