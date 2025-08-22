package gradetracker;

public class Stats {
    public final int count;
    public final double average;
    public final double highest;
    public final double lowest;
    public final String highestName;
    public final String lowestName;

    public Stats(int count, double average, double highest, double lowest,
                 String highestName, String lowestName) {
        this.count = count;
        this.average = average;
        this.highest = highest;
        this.lowest = lowest;
        this.highestName = highestName;
        this.lowestName = lowestName;
    }
}

