package iscteiul.ista.blackbattleship.selenide;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide.pages.GamePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Testes Selenide da user story US2:
 * <i>"Como jogador, quero jogar contra o robô, para treinar sem precisar de outro jogador."</i>
 */
@Epic("TestSuite_87907")
@Feature("US2 - Jogar contra o robô")
public class UserStory2SelenideTest extends BaseSelenideTest {

    private GamePage startGame() {
        homePage.clickPlayVsRobot().chooseNicknameIfAsked(NICKNAME);
        return page(GamePage.class).waitForGameToStart();
    }

    @Test
    @Story("US2")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US2 - O jogo contra o robô começa numa sala própria")
    @Description("Depois de escolher o nickname, o jogo começa numa sala com URL /en/r/...")
    public void gameVsRobotStartsInARoom() {
        startGame();

        webdriver().shouldHave(urlContaining("/en/r/"));
    }

    @Test
    @Story("US2")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US2 - O jogo mostra dois tabuleiros de 10x10")
    @Description("O jogo mostra dois tabuleiros de 100 células e o do jogador chama-se \"Your boats\".")
    public void gameShowsTwoBoards() {
        GamePage game = startGame();

        game.boards().shouldHave(size(2));
        game.boards().get(0).$$("td").shouldHave(size(100));
        game.boards().get(1).$$("td").shouldHave(size(100));
        game.myBoardHeader().shouldHave(exactText("Your boats"));
    }
}
