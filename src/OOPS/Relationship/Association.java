package OOPS.Relationship;

// Uses - A relationship


class Coach{
    private String name;

    Coach(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Player{
    private String name;
    private Coach coach;

    Player(String name){
        this.name = name;
    }

    Player(String name,Coach coach){
        this.name = name;
        this.coach = coach;
    }

    public String getName() {
        return name;
    }

    void showInfo(){
        System.out.println(name+" is a coachee of "+coach.getName());

    }
}
public class Association {

    public static void main(String args[]){

        Coach coach = new Coach("Lin Dan");

        Player player = new Player("Hari",coach);

        player.showInfo();


    }
}
