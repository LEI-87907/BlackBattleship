package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object (Selenide + Page Factory) da sala privada criada com "Play with a friend".
 */
public class InviteFriendPage {

    /** Zona do convite ("Share this link with a friend"). */
    @FindBy(css = "app-invite-friend")
    private SelenideElement invite;

    /** Ligação da sala para partilhar. */
    @FindBy(css = "app-invite-friend app-copy-text")
    private SelenideElement inviteLink;

    /** Botão "Leave room". */
    @FindBy(xpath = "//button[normalize-space()='Leave room']")
    private SelenideElement leaveRoomButton;

    /**
     * Devolve a zona do convite.
     *
     * @return elemento do convite
     */
    public SelenideElement invite() {
        return invite;
    }

    /**
     * Devolve a ligação da sala.
     *
     * @return texto da ligação
     */
    @Step("Ler a ligação da sala")
    public String inviteLink() {
        return inviteLink.shouldBe(visible).getText().trim();
    }

    /**
     * Sai da sala.
     *
     * @return a página inicial do Battleship
     */
    @Step("Clicar em \"Leave room\"")
    public HomePage leaveRoom() {
        leaveRoomButton.shouldBe(visible).click();
        return page(HomePage.class);
    }
}
