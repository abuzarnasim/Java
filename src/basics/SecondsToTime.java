package basics;

public class SecondsToTime {
    static void main() {
        int totalSeconds=7265;
        int hours=totalSeconds/3600;
        int minutes=(totalSeconds%3600)/60;
        int seconds=totalSeconds/60;

        IO.println("The time in hour minute & second is "+hours+"h "+minutes+"m "+seconds+"s");

    }
}
