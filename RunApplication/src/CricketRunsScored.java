public class CricketRunsScored extends Cricket {

    public CricketRunsScored(String batsmanName, String stadiumName, String runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    @Override
    public String getBatsman() {
        return batsmanName;
    }

    @Override
    public String getStadium() {
        return stadiumName;
    }

    @Override
    public String getRunsScored() {
        return runsScored;
    }

    public void printReport() {
        System.out.println("\n----- Batsman Runs Report -----");
        System.out.println("Batsman Name  : " + getBatsman());
        System.out.println("Stadium Name  : " + getStadium());
        System.out.println("Runs Scored   : " + getRunsScored());
    }
}
