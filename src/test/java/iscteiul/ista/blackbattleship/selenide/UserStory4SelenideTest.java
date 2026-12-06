package iscteiul.ista.blackbattleship.selenide;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide.pages.GamePage;
import iscteiul.ista.blackbattleship.selenide.pages.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverConditions.urlStartingWith;

/**
 * Testes Selenide da user story US4:
 * <i>"Como jogador, quero poder desistir de um jogo,
 * para sair de uma partida que já não quero terminar."</i>
 */
@Epic("TestSuite_87907")
@Feature("US4 - Desistir do jogo")
public class UserStory4SelenideTest extends BaseSelenideTest {

    private GamePage game;

    @BeforeEach
    public void startGameAndShoot() {
        homePage.clickPlayVsRobot().chooseNicknameIfAsked(NICKNAME);
        game = page(GamePage.class).waitForGameToStart();
        // depois do primeiro disparo o botão "Abort game" passa a "Resign"
        game.shootAt(0, 0);
        game.shotResult(0, 0);
    }

    @Test
    @Story("US4")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US4 - Confirmar a desistência termina o jogo")
    @Description("\"Resign\" pede confirmação e, confirmando, o jogo termina e volta à página do Battleship.")
    public void confirmResignLeavesTheGame() {
        game.clickResign();
        game.confirmDialog().shouldHave(text("Are you sure you want to continue?"));

        HomePage home = game.confirmResign();
        webdriver().shouldHave(urlStartingWith(HomePage.URL));
        home.isOpen();
    }

    @Test
    @Story("US4")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US4 - Cancelar a desistência mantém o jogo")
    @Description("Ao cancelar a desistência o jogador continua na sala de jogo.")
    public void cancelResignKeepsTheGame() {
        game.clickResign();
        game.confirmDialog().shouldBe(visible);
        game.cancelResign();

        game.confirmDialog().should(disappear);
        webdriver().shouldHave(urlContaining("/en/r/"));
        game.boards().shouldHave(size(2));
    }
}
