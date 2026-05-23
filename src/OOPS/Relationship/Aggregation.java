package OOPS.Relationship;

import java.util.Arrays;
import java.util.List;

class BattingTeam{
    private String teamName;
    private List<Player> players;


    BattingTeam(String teamName,List<Player> players){
        this.teamName = teamName;
        this.players = players;
    }


    void shpwPlayers(){
        players.forEach(player -> {
            System.out.println("Player Names "+player.getName());
        });
    }
}
public class Aggregation {

    public static void main(String[] args){
        Player p1 = new Player("Player1");
        Player p2 = new Player("Player2");

        BattingTeam battingTeam = new BattingTeam("MI", Arrays.asList(p1,p2));

        battingTeam.shpwPlayers();

    }
}
