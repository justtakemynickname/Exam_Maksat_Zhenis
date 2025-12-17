package exam;

public class Main {
    public static void main(String[] args) {
        Database mySqlDb = new MySQLDatabase();

        DataProcessor processor = new DataProcessor(mySqlDb);

        processor.process();
    }
}