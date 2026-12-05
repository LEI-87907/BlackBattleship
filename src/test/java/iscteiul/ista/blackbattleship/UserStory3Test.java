package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da user story US3:
 * <i>"Como jogador, quero disparar sobre uma posição do tabuleiro do adversário,
 * para tentar afundar os seus navios."</i>
 */
public class UserStory3Test {

    private static final String NICKNAME = "Pedro87907";

    private WebDriver driver;
    private UserStory3 page;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory3(driver);
        page.open();
        page.startGameVsRobot(NICKNAME);
        page.waitForGameToStart();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Na minha vez, o tabuleiro do adversário fica disponível para disparar. */
    @Test
    @DisplayName("US3 - O jogador tem a vez de disparar")
    public void playerGetsTurnToShoot() {
        assertTrue(page.waitForMyTurn(), "Devia ser a vez do jogador disparar");
    }

    /** Depois de disparar, a célula fica marcada como acerto ou água. */
    @Test
    @DisplayName("US3 - A célula atingida fica marcada como acerto ou água")
    public void shotMarksTheCell() {
        page.waitForMyTurn();
        page.shootAt(4, 4);

        String result = page.getShotResult(4, 4);
        assertTrue(List.of("hit", "no-hit").contains(result),
                "A célula devia ficar marcada como 'hit' ou 'no-hit', mas foi '" + result + "'");
    }
}
