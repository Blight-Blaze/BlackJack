public class Deck {
    public static int RandomInt (int Min, int Max){//random number generator.
        return (int)(Math.random() * (Max - Min) + Min);
    }
    int[]Cards=new int[52];
    int[]Deck=new int[52];
    int[]Discard=new int[52];
    int TopDeck = 0;
    int TopDiscard = 0;
    int Z = RandomInt(0,51);//this variable will select a random card. if that card has been shuffled it will go to the next one.
    public Deck(){//flashing a vaule for every card. 1-13 is Spades. 14-26 is Clubs. 27-39 is Diamonds. 40-52 is Hearts.
        for(int X=0;X<52;X++){
            Cards[X]=X+1;
        }
    }
    public void Shuffle(){

        for(int X=0;X<52;X++){
            if (X>50){
                Z++;
            }
            else{
                Z = RandomInt(0,51);
            }
            int Y = Cards[Z];
            if (Y<1){
                X=X-1;
                /*Z++;//A down side of sorting like this instead of randomly is that while this is faster certain numbers are more likly to be chosen than others.
                if (Z>51){//I went with this because full random is VERY slow and tends to break.
                    Z = 0;
                }*///no longer relevant. Random always got stuck on the last card but I fixed it.
            }
            else {
                Deck[X]=Y;
                Cards[Z]=0;
                Discard[X]=0;
            }
        }
    }
    public int[] Deal(){
        int temp;
        int suit=1;
        int[]value=new int[2];
        for (temp = Deck[TopDeck];temp>14;){
            temp=temp-13;
            suit++;
        }
        TopDeck++;
        value[0]=suit;
        value[1]=temp;
        return value;
    }
    public void Discard(int[] X){
        Discard[TopDiscard]=(X[0]*13)+X[1];
        TopDiscard++;
    }
}