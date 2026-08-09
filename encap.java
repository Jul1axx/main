public class encap{
    private String name;
    private int wins;
    private int losses;
    private String role;


    public encap(String name, int wins, int losses, String role) {
        this.name = name;
        this.wins = wins;
        this.losses = losses;
        this.role = role;
    }


    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public String getRole() {
        return role;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
