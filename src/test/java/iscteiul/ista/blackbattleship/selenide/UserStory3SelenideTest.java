package iscteiul.ista.blackbattleship.selenide;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide.pages.GamePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes Selenide da user story US3:
 * <i>"Como jogador, quero disparar sobre uma posição do tabuleiro do adversário,
 * para tentar afundar os seus navios."</i>
 */
@Epic("TestSuite_87907")
@Feature("US3 - Disparar sobre o adversário")
public class UserStory3SelenideTest extends BaseSelenideTest {

    private GamePage game;

    @BeforeEach
    public void startGame() {
        homePage.clickPlayVsRobot().chooseNicknameIfAsked(NICKNAME);
        game = page(GamePage.class).waitForGameToStart();
    }

    @Test
    @Story("US3")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US3 - O jogador tem a vez de disparar")
    @Description("Na vez do jogador, o tabuleiro do adversário fica ativo.")
    public void playerGetsTurnToShoot() {
        game.waitForMyTurn().shouldBe(visible);
    }

    @Test
    @Story("US3")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US3 - A célula atingida fica marcada como acerto ou água")
    @Description("Depois de disparar na célula (4, 4) do adversário, a célula fica marcada como hit ou no-hit.")
    public void shotMarksTheCell() {
        game.shootAt(4, 4);

        String result = game.shotResult(4, 4);
        assertTrue(List.of("hit", "no-hit").contains(result));
    }
}
