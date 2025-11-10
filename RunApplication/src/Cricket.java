public abstract class Cricket implements iCricket {
    protected String batsmanName;
    protected String stadiumName;
    protected String runsScored;

    public Cricket(String batsmanName, String stadiumName, String runsScored) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }
}
