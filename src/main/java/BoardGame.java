public class BoardGame {
    private int id;
    private String title;
    private int maxPlayers;
    private double pricePerDay;
    private boolean isAvailable;

    public BoardGame(int id, String title, int maxPlayers, double pricePerDay) {
        this.id = id;
        this.title = title;
        this.maxPlayers = maxPlayers;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}