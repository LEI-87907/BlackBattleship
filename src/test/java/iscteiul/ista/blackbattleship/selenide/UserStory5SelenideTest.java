package iscteiul.ista.blackbattleship.selenide;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide.pages.HomePage;
import iscteiul.ista.blackbattleship.selenide.pages.InviteFriendPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlStartingWith;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes Selenide da user story US5:
 * <i>"Como jogador, quero criar uma sala privada e obter uma ligação para partilhar,
 * para jogar com um amigo."</i>
 */
@Epic("TestSuite_87907")
@Feature("US5 - Jogar com um amigo")
public class UserStory5SelenideTest extends BaseSelenideTest {

    private InviteFriendPage room;

    @BeforeEach
    public void createRoom() {
        homePage.clickPlayWithFriend().chooseNicknameIfAsked(NICKNAME);
        room = page(InviteFriendPage.class);
        room.invite().shouldBe(visible);
    }

    @Test
    @Story("US5")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US5 - É mostrada a ligação da sala para partilhar")
    @Description("\"Play with a friend\" cria uma sala e mostra \"Share this link with a friend\" com a ligação da sala atual.")
    public void roomLinkIsShown() {
        room.invite().shouldHave(text("Share this link with a friend"));

        String link = room.inviteLink();
        assertTrue(link.startsWith("https://papergames.io/en/r/"), "Ligação inesperada: " + link);
        assertTrue(link.startsWith(url()), "A ligação devia ser a da sala atual");
    }

    @Test
    @Story("US5")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US5 - Leave room volta à página do Battleship")
    @Description("\"Leave room\" sai da sala e volta à página do Battleship.")
    public void leaveRoomGoesBack() {
        room.leaveRoom();

        webdriver().shouldHave(urlStartingWith(HomePage.URL));
    }
}
