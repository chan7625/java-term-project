public class Raid {
    private String name;
    private int item_level;
    private int trade_Gold;
    private int bound_Gold;

    public Raid(String name, int item_level, int trade_Gold, int bound_Gold) {
        this.name = name;
        this.item_level = item_level;
        this.trade_Gold = trade_Gold;
        this.bound_Gold = bound_Gold;
    }

    public String getName() {
        return name;
    }
    public int getlevel() {
        return item_level;
    }
    public int gettGold() {
        return trade_Gold;
    }
    public int getbGold() {
        return bound_Gold;
    }
}