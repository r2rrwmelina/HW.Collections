import java.util.ArrayList;
import java.util.List;

public class Game {
    List<Player> registeredPlayers = new ArrayList<>();

    public List<Player> getRegisteredPlayers() {
        return registeredPlayers;
    }

    public Player findPlayerByName(String name) {
        for (Player registeredPlayer : registeredPlayers) {
            if (registeredPlayer.getName().equals(name)) {
                return registeredPlayer;
            }
        }
        return null;
    }

    public void register(Player player) {
        registeredPlayers.add(player);
    }

    public int round(String playerName1, String playerName2) {
        Player player1 = findPlayerByName(playerName1);
        Player player2 = findPlayerByName(playerName2);
        if (player1 == null) {
            throw new NotRegisteredException(
                    "Игрок " + playerName1 + " незарегистрирован."
            );
        }
        if (player2 == null) {
            throw new NotRegisteredException(
                    "Игрок " + playerName2 + " незарегистрирован."
            );
        }
        int player1Strength = player1.getStrength();
        int player2Strength = player2.getStrength();
        if (player1Strength > player2Strength) {
            return 1;
        }
        if (player2Strength > player1Strength) {
            return 2;
        } else {
            return 0;
        }
    }
}