import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameTest {

    @Test
    @DisplayName("모든 투구가 0핀이면 총점은 0이다")
    void gutterGameScoresZero() {
        Game game = new Game();

        for (int i = 0; i < 20; i++) {
            game.roll(0);
        }

        assertEquals(0, game.score());
    }

    @Test
    @DisplayName("퍼펙트 게임의 총점은 300이다")
    void perfectGameScoresThreeHundred() {
        Game game = new Game();

        for (int i = 0; i < 12; i++) {
            game.roll(10);
        }

        assertEquals(300, game.score());
    }

    @Test
    @DisplayName("스트라이크 이후 두 투구가 보너스로 더해진다")
    void strikeFrameAddsNextTwoRollsAsBonus() {
        Game game = new Game();

        game.roll(10); // 1프레임 스트라이크
        game.roll(3);
        game.roll(4);  // 2프레임
        for (int i = 0; i < 16; i++) {
            game.roll(0); // 3~10프레임
        }

        assertEquals(24, game.score());
    }

    @Test
    @DisplayName("스페어 이후 다음 투구가 보너스로 더해진다")
    void spareFrameAddsNextRollAsBonus() {
        Game game = new Game();

        game.roll(5);
        game.roll(5); // 1프레임 스페어
        for (int i = 0; i < 18; i++) {
            game.roll(3); // 2~10프레임
        }

        assertEquals(67, game.score());
    }
}
