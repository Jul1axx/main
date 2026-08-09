public class Main {
    public static void main(String[] args) {
        String[][] Data = {
            {"Karltzy", "10", "1", "Jungler"},
            {"Oheb", "8", "3", "Gold Laner"},
            {"OhMyV33nus", "9", "2", "Roamer"},
            {"Edward", "7", "4", "EXP Laner"},
            {"Hadji", "8", "2", "Mid Laner"}
        };

        
        encap[] players = new encap[Data.length];

       
        for (int i = 0; i < Data.length; i++) {
            String name = Data[i][0];
            int wins = Integer.parseInt(Data[i][1]);
            int losses = Integer.parseInt(Data[i][2]);
            String role = Data[i][3];

            players[i] = new encap(name, wins, losses, role);
        }


        System.out.println("--- E-Sports Player Statistics ---");
        for (encap player : players) {
            System.out.println(
                "Player: " + player.getName() +
                " | Wins: " + player.getWins() +
                " | Losses: " + player.getLosses() +
                " | Role: " + player.getRole()
            );
            }
            }
        }