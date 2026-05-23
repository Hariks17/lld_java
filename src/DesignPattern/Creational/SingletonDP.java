package DesignPattern.Creational;


class DBConnector{
//    private DBConnector dbConnector = new DBConnector(); // Eager Loading
    private DBConnector dbConnector; // Lazy Loading

    public DBConnector getInstance(){
        if(dbConnector == null){
            dbConnector = new DBConnector();
        }
        return dbConnector;

    }
}


public class SingletonDP {
}
