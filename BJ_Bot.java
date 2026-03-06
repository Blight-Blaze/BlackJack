public class BJ_Bot {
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

    int[] Hand = new int[12];//If you have twelve cards you are guaranteed to have busted.
    int Aces = 0;
    int Score = 0;
    int Cards = 0;
    int Bust = 0;
    public BJ_Bot(){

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
        else {
            if (Score<17){//Hit
                return 1;
            }
            else {//Stand
                return 2;
            }
        }
    }
    public void Hit(int[] X){//Gaining a card.
        if (Bust==1){
            return;
        }
        System.out.println("The House was dealt a:");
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
    public void Show(int[] X){
        Print(X);
    }
}