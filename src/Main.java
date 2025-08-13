import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {
    //declaring game variables
    public static int roundsLeft = 7;
    public static int cardsThisRound = 7;
    public static boolean gameInProgress = false;
    public static String winner;
    public static int playerNo;
    public static ArrayList<String> cardDeck = new ArrayList<>();
    public static String cardValues [] = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
    public static String suitsValues[] = {"Spades","Clubs","Hearts","Diamonds"};
    public static ArrayList<String> playerHand = new ArrayList<>();
    public static ArrayList<String> compHand = new ArrayList<>();


    /*
     * App stages:6
     * 1. Confirm how many players
     * 2. Deal cards
     * 3. Declare trump suit for the round
     * 4. Output and ask for players choice
     * 
     * 
     * New game functionality to reset back to the beginning
     */

    public static void createCardDeck() {
        if (cardDeck != null){
            cardDeck.clear();
        }

        //repeat for each suit
        for (int suit = 0 ; suit < suitsValues.length; suit ++){
            //repeat for each number from 0-12
            for (int i = 0; i < 13; i++){

                //create an ID for each card in the deck
                String card = Integer.toString(suit) + Integer.toString(i);

                cardDeck.add(card);
            }
        }
        
    }

    public static void dealCards(int cardsThisHand){
        //clear any cards already in Player and Computer's hand
        playerHand.clear();
        compHand.clear();
        if(cardsThisHand < 1){
            System.out.println("Error there should be a winner by now!");
            return;
        }
            //Loop throught the number of cards to be dealt in this hand
        for (int i = 0; i < cardsThisHand; i++){
            //Deal a card to the user first
                Random rand = new Random();

                int playerHandIndex = rand.nextInt(cardDeck.size());
                playerHand.add(cardDeck.get(playerHandIndex));
                cardDeck.remove(playerHandIndex);

            //Deal a card to the computer second
                int compHandIndex = rand.nextInt(cardDeck.size());
                compHand.add(cardDeck.get(compHandIndex));
                cardDeck.remove(compHandIndex);
        }

        //Sort hands to make them easier to read

        Collections.sort(playerHand);
        Collections.sort(compHand);


        //Reset the card deck
        createCardDeck();
    }

    public static String returnHand(ArrayList<String> hand){
        String output = "";
        for (String card : hand){
            output += returnCardName(card) + " | ";
        }

        return output;
    }

    public static String returnCardName(String cardID){
        int suitID = Integer.parseInt(cardID.substring(0,1));
        int cardValueID = Integer.parseInt(cardID.substring(1));


        return (cardValues[cardValueID] + " of " + suitsValues[suitID]);
    }

    public static void initializeGame(){
        createCardDeck();
        if (gameInProgress){
            System.out.println("Starting new game...");
        } else { 
            
        }
        
        roundsLeft = 7;
        cardsThisRound = 7;
        playerNo = howManyPlayers();


    }

    public static int howManyPlayers(){
        boolean intSuccessful = false;
        Scanner playerNoScanner = new Scanner(System.in);
        System.out.print("How many people are playing against the computer?: ");
        int output = 1;
        
        do {
            try {
                output = playerNoScanner.nextInt();
                intSuccessful = true;
            } catch (Exception e) {
                System.out.println("Please enter the number of players as a whole number between 1 and 3: ");
            }
            
        } while (!intSuccessful);
        
        return output;
    }

    public static String compPlayCard(ArrayList<String> computerHand, int selectedSuit, int trumpSuit){

        String highestSuitCard = "";
        String highestTrumpCard = "";
        String lowestCardInHand = "";

        //Loop through each card in the array
        for (String card : computerHand){
            
            int cardSuit = Integer.parseInt(card.substring(0,1));
            int cardNumber = Integer.parseInt(card.substring(1));

            if (cardSuit == selectedSuit){
                    //if it's the highest card on the selected Suit, add to that variable

                if (highestSuitCard.isEmpty()){
                    highestSuitCard = card;
                } else if (cardNumber > Integer.parseInt(highestSuitCard.substring(1))){
                    highestSuitCard = card;
                }

            } else if (cardSuit == trumpSuit){
                    //if it's the highest card on the selected Suit, add to that variable
                if (highestTrumpCard.isEmpty()){
                    highestTrumpCard = card;
                } else if (cardNumber > Integer.parseInt(highestTrumpCard.substring(1))){
                    highestTrumpCard = card;
                }

            } else {
                if (lowestCardInHand.isEmpty()){
                    lowestCardInHand = card;
                } else if (cardNumber < Integer.parseInt(lowestCardInHand.substring(1))){
                    lowestCardInHand = card;
                }
            }
        
                
        }
        if(!highestSuitCard.isEmpty()){
                return highestSuitCard;
            } else if (!highestTrumpCard.isEmpty()){
                return highestTrumpCard;
            } else {
                return lowestCardInHand;
            }
    }

     public static void main(String[] args) throws Exception  {
        //declaring game variables
        System.out.println("Hello!\fWelcome to WhistJava!");
        initializeGame();

        dealCards(7);
        
        System.out.println(returnCardName(compPlayCard(compHand, 3, 1)));
    }
}
