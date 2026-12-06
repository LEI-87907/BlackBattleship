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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da user story US2:
 * <i>"Como jogador, quero jogar contra o robô, para treinar sem precisar de outro jogador."</i>
 */
public class UserStory2Test {

    private static final String NICKNAME = "Pedro87907";

    private WebDriver driver;
    private UserStory2 page;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory2(driver);
        page.open();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Depois de escolher o nickname, o jogo começa numa sala própria. */
    @Test
    @DisplayName("US2 - O jogo contra o robô começa numa sala própria")
    public void gameVsRobotStartsInARoom() {
        page.startGameVsRobot(NICKNAME);

        assertTrue(page.waitForGameToStart(), "O jogo contra o robô devia começar");
        assertTrue(page.getCurrentUrl().contains("/en/r/"), "O URL devia ser o de uma sala de jogo");
    }

    /** O jogo mostra dois tabuleiros de 10x10, sendo o meu o "Your boats". */
    @Test
    @DisplayName("US2 - O jogo mostra dois tabuleiros de 10x10")
    public void gameShowsTwoBoards() {
        page.startGameVsRobot(NICKNAME);
        page.waitForGameToStart();

        assertEquals(2, page.getNumberOfBoards());
        assertEquals(100, page.getNumberOfCells(0));
        assertEquals(100, page.getNumberOfCells(1));
        assertEquals("Your boats", page.getMyBoardTitle());
    }
}
