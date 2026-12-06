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
 * Testes de caixa-preta da user story US1:
 * <i>"Como visitante, quero escolher um nickname quando começo a jogar,
 * para poder jogar sem criar conta."</i>
 */
public class UserStory1Test {

    private static final String NICKNAME = "Pedro87907";

    private WebDriver driver;
    private UserStory1 page;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory1(driver);
        page.open();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Sem sessão iniciada, "Play vs robot" pede o nickname na janela "Who are you?". */
    @Test
    @DisplayName("US1 - Play vs robot pede o nickname")
    public void playVsRobotAsksForNickname() {
        page.clickPlayVsRobot();

        assertTrue(page.isNicknameDialogDisplayed(), "A janela de escolha do nickname devia aparecer");
        assertEquals("Who are you?", page.getNicknameDialogTitle());
    }

    /** Com um nickname válido a janela fecha e o nickname passa a ser mostrado. */
    @Test
    @DisplayName("US1 - Nickname válido é aceite e mostrado")
    public void validNicknameIsAccepted() {
        page.clickPlayVsRobot();
        page.enterNickname(NICKNAME);

        assertTrue(page.isNicknameDialogClosed(), "A janela do nickname devia fechar");
        assertTrue(page.isNicknameShown(NICKNAME), "O nickname devia ser mostrado na página");
    }

    /** Com o nickname vazio a janela não fecha. */
    @Test
    @DisplayName("US1 - Nickname vazio não é aceite")
    public void emptyNicknameIsRejected() throws InterruptedException {
        page.clickPlayVsRobot();
        page.enterNickname("");
        Thread.sleep(1500); // dá tempo à página para reagir ao clique

        assertTrue(page.isNicknameDialogDisplayed(), "A janela do nickname devia continuar aberta");
    }
}
