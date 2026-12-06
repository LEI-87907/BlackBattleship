package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.or;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Selenide + Page Factory) da sala de jogo do Battleship ({@code /en/r/...}).
 */
public class GamePage {

    /** Tabuleiros do jogo (o meu e o do adversário). */
    @FindBy(css = "table.table-board")
    private ElementsCollection boards;

    /** Cabeçalho do meu tabuleiro ("Your boats"). */
    @FindBy(css = "div.current-player div.header")
    private SelenideElement myBoardHeader;

    /** Tabuleiro do adversário quando é a minha vez de jogar. */
    @FindBy(css = "div.opponent:not(.disable) table.table-board")
    private SelenideElement activeOpponentBoard;

    /** Botão "Resign" (ou "Abort game", antes do primeiro disparo). */
    @FindBy(xpath = "//button[normalize-space()='Resign' or normalize-space()='Abort game']")
    private SelenideElement resignButton;

    /** Janela de confirmação da desistência. */
    @FindBy(css = "mat-dialog-container")
    private SelenideElement confirmDialog;

    /** Botão "Resign" da janela de confirmação. */
    @FindBy(css = "mat-dialog-container button.btn-danger")
    private SelenideElement confirmResignButton;

    /** Botão "Cancel" da janela de confirmação. */
    @FindBy(xpath = "//mat-dialog-container//button[normalize-space()='Cancel']")
    private SelenideElement cancelButton;

    /**
     * Espera que o jogo comece: URL de sala e dois tabuleiros.
     *
     * @return a própria página
     */
    @Step("Esperar que o jogo comece")
    public GamePage waitForGameToStart() {
        webdriver().shouldHave(urlContaining("/en/r/"));
        boards.shouldHave(size(2));
        return this;
    }

    /**
     * Devolve os tabuleiros.
     *
     * @return coleção com os tabuleiros
     */
    public ElementsCollection boards() {
        return boards;
    }

    /**
     * Devolve o cabeçalho do meu tabuleiro.
     *
     * @return elemento do cabeçalho
     */
    public SelenideElement myBoardHeader() {
        return myBoardHeader;
    }

    /**
     * Espera que seja a minha vez de jogar.
     *
     * @return o tabuleiro do adversário ativo
     */
    @Step("Esperar pela minha vez de jogar")
    public SelenideElement waitForMyTurn() {
        return activeOpponentBoard.shouldBe(visible);
    }

    /**
     * Devolve uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return a célula
     */
    public SelenideElement opponentCell(int row, int column) {
        return $("div.opponent td.cell-" + row + "-" + column);
    }

    /**
     * Dispara sobre uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    @Step("Disparar sobre a célula ({row}, {column}) do adversário")
    public void shootAt(int row, int column) {
        waitForMyTurn();
        opponentCell(row, column).shouldBe(visible).click();
    }

    /**
     * Devolve a marca (svg) de uma célula do adversário, que depois do disparo
     * tem a classe {@code hit} ou {@code no-hit}.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return o elemento svg da célula
     */
    public SelenideElement shotMarker(int row, int column) {
        return opponentCell(row, column).$("svg");
    }

    /**
     * Espera que a célula fique marcada e devolve o resultado.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return "hit" ou "no-hit"
     */
    @Step("Ler o resultado do disparo na célula ({row}, {column})")
    public String shotResult(int row, int column) {
        SelenideElement marker = shotMarker(row, column)
                .shouldHave(or("marcada como hit ou no-hit", cssClass("hit"), cssClass("no-hit")));
        return marker.getDomAttribute("class").contains("no-hit") ? "no-hit" : "hit";
    }

    /** Clica em "Resign". */
    @Step("Clicar em \"Resign\"")
    public void clickResign() {
        resignButton.click();
    }

    /**
     * Devolve a janela de confirmação.
     *
     * @return elemento da janela
     */
    public SelenideElement confirmDialog() {
        return confirmDialog;
    }

    /**
     * Confirma a desistência.
     *
     * @return a página inicial do Battleship
     */
    @Step("Confirmar a desistência")
    public HomePage confirmResign() {
        confirmResignButton.click();
        return com.codeborne.selenide.Selenide.page(HomePage.class);
    }

    /** Cancela a desistência. */
    @Step("Cancelar a desistência")
    public void cancelResign() {
        cancelButton.click();
    }
}
