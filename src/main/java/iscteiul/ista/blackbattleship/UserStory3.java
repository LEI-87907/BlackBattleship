package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da user story US3 — disparar sobre uma posição do tabuleiro do adversário.
 * <p>
 * Cenário (Selenium IDE: {@code UserStoryTest3}): começar um jogo contra o robô,
 * esperar pela minha vez e clicar numa célula do tabuleiro do adversário; a célula
 * fica marcada como acerto ({@code hit}) ou água ({@code no-hit}).
 */
public class UserStory3 extends UserStory2 {

    /** Tabuleiro do adversário quando está ativo, isto é, quando é a minha vez de jogar. */
    private static final By OPPONENT_BOARD_ACTIVE = By.cssSelector("div.opponent:not(.disable) table.table-board");

    /**
     * Cria o Page Object da US3.
     *
     * @param driver WebDriver usado nos testes
     */
    public UserStory3(WebDriver driver) {
        super(driver);
    }

    /**
     * Localizador de uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return localizador da célula
     */
    private By opponentCell(int row, int column) {
        return By.cssSelector("div.opponent td.cell-" + row + "-" + column);
    }

    /**
     * Espera que seja a minha vez de jogar (o tabuleiro do adversário fica ativo).
     *
     * @return true se for a minha vez dentro do tempo limite
     */
    public boolean waitForMyTurn() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(OPPONENT_BOARD_ACTIVE));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Dispara sobre uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void shootAt(int row, int column) {
        click(visible(opponentCell(row, column)));
    }

    /**
     * Espera que a célula fique marcada e devolve o resultado do disparo.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return "hit" se acertou num navio, "no-hit" se foi água, ou "" se a célula não foi marcada
     */
    public String getShotResult(int row, int column) {
        By marker = By.cssSelector("div.opponent td.cell-" + row + "-" + column + " svg");
        try {
            WebElement svg = wait.until(d -> d.findElements(marker).stream()
                    .filter(e -> e.getDomAttribute("class") != null && e.getDomAttribute("class").contains("hit"))
                    .findFirst().orElse(null));
            return svg.getDomAttribute("class").contains("no-hit") ? "no-hit" : "hit";
        } catch (TimeoutException e) {
            return "";
        }
    }
}
