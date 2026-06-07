public class Character {
    private String name;
    private String job;
    private double item_level;

    public Character(String name, String job, double item_level) {
        this.name = name;
        this.job = job;
        this.item_level = item_level;
    }

    public String getName() {
        return name;
    }
    public String getjob() {
        return job;
    }
    public double getlebel() {
        return item_level;
    }
}
