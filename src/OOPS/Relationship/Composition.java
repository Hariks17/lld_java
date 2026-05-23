package OOPS.Relationship;

import java.util.ArrayList;
import java.util.List;

class GameSet{
    private int setNumber;
    private int scoreA, scoreB;

    GameSet(int setNumber, int scoreA, int scoreB) {
        this.setNumber = setNumber;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
    }

    public void showResult() {
        System.out.println("  Set " + setNumber + ": " + scoreA + " - " + scoreB);
    }
}

class Match{
    private String player1,player2;
    private List<GameSet> gameSets;

    Match(String player1,String player2){
        this.player1 = player1;
        this.player2 = player2;
        this.gameSets = new ArrayList<>();
    }

    public void addSet(int scoreA, int scoreB) {
        gameSets.add(new GameSet(gameSets.size() + 1, scoreA, scoreB)); // Match creates its own Sets
    }

    public void showMatchSummary() {
        System.out.println("Match: " + player1 + " vs " + player2);
        for (GameSet s : gameSets) {
            s.showResult();
        }
        // When Match is destroyed, all GameSet objects are destroyed too
    }
}

public class Composition {
    public static void main(String[] args){

        Match match = new Match("A","B");
        match.addSet(20,19);
        match.addSet(20,14);

        match.showMatchSummary();
    }
}
