package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da user story US4:
 * <i>"Como jogador, quero poder desistir de um jogo,
 * para sair de uma partida que já não quero terminar."</i>
 */
public class UserStory4Test {

    private static final String NICKNAME = "Pedro87907";

    private WebDriver driver;
    private UserStory4 page;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory4(driver);
        page.open();
        page.startGameVsRobot(NICKNAME);
        page.waitForGameToStart();
        // depois do primeiro disparo o botão "Abort game" passa a "Resign"
        page.waitForMyTurn();
        page.shootAt(0, 0);
        page.getShotResult(0, 0);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** "Resign" pede confirmação e, confirmando, o jogo termina e volta à página do Battleship. */
    @Test
    @DisplayName("US4 - Confirmar a desistência termina o jogo")
    public void confirmResignLeavesTheGame() {
        page.clickResign();
        assertTrue(page.getConfirmationText().contains("Are you sure you want to continue?"));

        page.confirmResign();
        assertTrue(page.isBackOnBattleshipPage(), "Devia voltar à página do Battleship");
    }

    /** Cancelar a desistência mantém o jogador no jogo. */
    @Test
    @DisplayName("US4 - Cancelar a desistência mantém o jogo")
    public void cancelResignKeepsTheGame() {
        page.clickResign();
        page.cancelResign();

        assertTrue(page.isStillInGame(), "O jogador devia continuar no jogo");
    }
}
