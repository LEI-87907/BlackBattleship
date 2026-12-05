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
 * Testes de caixa-preta da user story US5:
 * <i>"Como jogador, quero criar uma sala privada e obter uma ligação para partilhar,
 * para jogar com um amigo."</i>
 */
public class UserStory5Test {

    private static final String NICKNAME = "Pedro87907";

    private WebDriver driver;
    private UserStory5 page;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        page = new UserStory5(driver);
        page.open();
        page.createRoomForFriend(NICKNAME);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** "Play with a friend" cria uma sala e mostra a ligação para partilhar. */
    @Test
    @DisplayName("US5 - É mostrada a ligação da sala para partilhar")
    public void roomLinkIsShown() {
        assertTrue(page.isInviteDisplayed(), "Devia aparecer o convite ao amigo");
        assertTrue(page.getInviteText().contains("Share this link with a friend"));

        String link = page.getInviteLink();
        assertTrue(link.startsWith("https://papergames.io/en/r/"), "Ligação inesperada: " + link);
        assertTrue(link.startsWith(page.getCurrentUrl()), "A ligação devia ser a da sala atual");
    }

    /** "Leave room" sai da sala e volta à página do Battleship. */
    @Test
    @DisplayName("US5 - Leave room volta à página do Battleship")
    public void leaveRoomGoesBack() {
        page.isInviteDisplayed();
        page.leaveRoom();

        assertTrue(page.isBackOnBattleshipPage(), "Devia voltar à página do Battleship");
    }
}
