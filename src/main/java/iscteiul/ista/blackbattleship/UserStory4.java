package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da user story US4 — desistir de um jogo.
 * <p>
 * Cenário (Selenium IDE: {@code UserStoryTest4}): começar um jogo contra o robô,
 * fazer um disparo, clicar em "Resign", confirmar na janela
 * "Are you sure you want to continue?" e voltar à página do Battleship.
 */
public class UserStory4 extends UserStory3 {

    /** Janela de confirmação ("Are you sure you want to continue?"). */
    private static final By CONFIRM_DIALOG = By.cssSelector("mat-dialog-container");

    /** Botão "Resign" (ou "Abort game", antes do primeiro disparo). */
    @FindBy(xpath = "//button[normalize-space()='Resign' or normalize-space()='Abort game']")
    private WebElement resignButton;

    /** Botão "Resign" da janela de confirmação. */
    @FindBy(css = "mat-dialog-container button.btn-danger")
    private WebElement confirmResignButton;

    /** Botão "Cancel" da janela de confirmação. */
    @FindBy(xpath = "//mat-dialog-container//button[normalize-space()='Cancel']")
    private WebElement cancelButton;

    /**
     * Cria o Page Object da US4.
     *
     * @param driver WebDriver usado nos testes
     */
    public UserStory4(WebDriver driver) {
        super(driver);
    }

    /** Clica em "Resign" durante o jogo. */
    public void clickResign() {
        click(resignButton);
    }

    /**
     * Devolve o texto da janela de confirmação.
     *
     * @return texto da janela (por exemplo "Are you sure you want to continue?")
     */
    public String getConfirmationText() {
        return visible(CONFIRM_DIALOG).getText();
    }

    /** Confirma a desistência clicando em "Resign" na janela de confirmação. */
    public void confirmResign() {
        click(confirmResignButton);
    }

    /** Cancela a desistência clicando em "Cancel" na janela de confirmação. */
    public void cancelResign() {
        click(cancelButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CONFIRM_DIALOG));
    }

    /**
     * Indica se o jogador continua dentro da sala de jogo.
     *
     * @return true se o URL ainda for o de uma sala ({@code /en/r/...})
     */
    public boolean isStillInGame() {
        try {
            wait.until(ExpectedConditions.urlContains("/en/r/"));
            return driver.findElements(By.cssSelector("table.table-board")).size() == 2;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
