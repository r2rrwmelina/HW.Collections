import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.asList;

public class GameTest {

    Player player1 = new Player(22, "sasha05", 1);
    Player player2 = new Player(11, "vova02", 0);
    Player player3 = new Player(43, "anya97", 0);

    Game game = new Game();

    @BeforeEach
    public void set() {
        game.register(player1);
        game.register(player2);
        game.register(player3);
    }

    @Test
    public void shouldAddPlayersToRegisteredList() {

        List<Player> expected = asList(player1, player2, player3);
        List<Player> actual = game.getRegisteredPlayers();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldToWinPlayer1() {

        int expected = 1;
        int actual = game.round("sasha05", "vova02");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldToWinPlayer2() {

        int expected = 2;
        int actual = game.round("vova02", "sasha05");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldToWinNoOne() {

        int expected = 0;
        int actual = game.round("vova02", "anya97");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotStartRoundWithNonRegisteredPlayer2() {

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("vova02", "NonRegisteredPlayer");
        });
    }

    @Test
    public void shouldNotStartRoundWithNonRegisteredPlayer1() {

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Nonregistered", "vova02");
        });
    }
}