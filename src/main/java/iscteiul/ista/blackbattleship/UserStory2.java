package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Page Object da user story US2 — jogar contra o robô.
 * <p>
 * Cenário (Selenium IDE: {@code UserStoryTest2}): abrir a página do Battleship,
 * clicar em "Play vs robot", escolher o nickname e esperar que o jogo comece
 * numa sala própria ({@code /en/r/...}) com os dois tabuleiros.
 */
public class UserStory2 extends PaperGamesPage {

    /** Tabuleiros do jogo (o meu e o do adversário). */
    @FindBy(css = "table.table-board")
    private List<WebElement> boards;

    /** Cabeçalho do meu tabuleiro ("Your boats"). */
    @FindBy(css = "div.current-player div.header")
    private WebElement myBoardHeader;

    /**
     * Cria o Page Object da US2.
     *
     * @param driver WebDriver usado nos testes
     */
    public UserStory2(WebDriver driver) {
        super(driver);
    }

    /**
     * Começa um jogo contra o robô: clica em "Play vs robot" e escolhe o nickname.
     *
     * @param nickname nickname a usar
     */
    public void startGameVsRobot(String nickname) {
        clickPlayVsRobot();
        chooseNicknameIfAsked(nickname);
    }

    /**
     * Espera que o jogo comece, isto é, que o browser entre numa sala de jogo
     * e que os tabuleiros sejam mostrados.
     *
     * @return true se o jogo começou dentro do tempo limite
     */
    public boolean waitForGameToStart() {
        try {
            wait.until(ExpectedConditions.urlContains("/en/r/"));
            wait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector("table.table-board"), 2));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Devolve o número de tabuleiros mostrados.
     *
     * @return número de tabuleiros
     */
    public int getNumberOfBoards() {
        return boards.size();
    }

    /**
     * Devolve o número de células de um tabuleiro.
     *
     * @param index 0 para o primeiro tabuleiro, 1 para o segundo
     * @return número de células (10x10 = 100)
     */
    public int getNumberOfCells(int index) {
        return boards.get(index).findElements(By.tagName("td")).size();
    }

    /**
     * Devolve o título do meu tabuleiro.
     *
     * @return título (por exemplo "Your boats")
     */
    public String getMyBoardTitle() {
        return wait.until(ExpectedConditions.visibilityOf(myBoardHeader)).getText().trim();
    }
}
