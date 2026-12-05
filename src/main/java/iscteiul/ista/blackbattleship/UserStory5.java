package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da user story US5 — criar uma sala privada para jogar com um amigo.
 * <p>
 * Cenário (Selenium IDE: {@code UserStoryTest5}): abrir a página do Battleship,
 * clicar em "Play with a friend", escolher o nickname, ver a mensagem
 * "Share this link with a friend" com a ligação da sala e sair com "Leave room".
 */
public class UserStory5 extends PaperGamesPage {

    /** Zona do convite ao amigo. */
    private static final By INVITE = By.cssSelector("app-invite-friend");

    /** Ligação da sala que se partilha com o amigo. */
    @FindBy(css = "app-invite-friend app-copy-text")
    private WebElement inviteLink;

    /** Botão "Leave room". */
    @FindBy(xpath = "//button[normalize-space()='Leave room']")
    private WebElement leaveRoomButton;

    /**
     * Cria o Page Object da US5.
     *
     * @param driver WebDriver usado nos testes
     */
    public UserStory5(WebDriver driver) {
        super(driver);
    }

    /**
     * Cria uma sala privada: clica em "Play with a friend" e escolhe o nickname.
     *
     * @param nickname nickname a usar
     */
    public void createRoomForFriend(String nickname) {
        clickPlayWithFriend();
        chooseNicknameIfAsked(nickname);
    }

    /**
     * Indica se a zona de convite ao amigo está visível.
     *
     * @return true se a zona de convite estiver visível
     */
    public boolean isInviteDisplayed() {
        try {
            visible(INVITE);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Devolve o texto da zona de convite.
     *
     * @return texto (por exemplo "Share this link with a friend ...")
     */
    public String getInviteText() {
        return visible(INVITE).getText();
    }

    /**
     * Devolve a ligação da sala para partilhar com o amigo.
     *
     * @return ligação da sala (https://papergames.io/en/r/...)
     */
    public String getInviteLink() {
        return wait.until(ExpectedConditions.visibilityOf(inviteLink)).getText().trim();
    }

    /** Sai da sala clicando em "Leave room". */
    public void leaveRoom() {
        click(leaveRoomButton);
    }
}
