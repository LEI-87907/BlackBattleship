package iscteiul.ista.blackbattleship.selenide;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide.pages.NicknameDialog;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;

/**
 * Testes Selenide da user story US1:
 * <i>"Como visitante, quero escolher um nickname quando começo a jogar,
 * para poder jogar sem criar conta."</i>
 */
@Epic("TestSuite_87907")
@Feature("US1 - Escolher nickname")
public class UserStory1SelenideTest extends BaseSelenideTest {

    @Test
    @Story("US1")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US1 - Play vs robot pede o nickname")
    @Description("Sem sessão iniciada, ao clicar em \"Play vs robot\" aparece a janela \"Who are you?\".")
    public void playVsRobotAsksForNickname() {
        NicknameDialog dialog = homePage.clickPlayVsRobot();

        dialog.dialog().shouldBe(visible);
        dialog.title().shouldHave(exactText("Who are you?"));
    }

    @Test
    @Story("US1")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US1 - Nickname válido é aceite e mostrado")
    @Description("Com um nickname válido a janela fecha e o nickname passa a ser mostrado na página.")
    public void validNicknameIsAccepted() {
        NicknameDialog dialog = homePage.clickPlayVsRobot();
        dialog.enterNickname(NICKNAME);

        dialog.dialog().should(disappear);
        $$x("//*[contains(normalize-space(text()), '" + NICKNAME + "')]").findBy(visible).shouldBe(visible);
    }

    @Test
    @Story("US1")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US1 - Nickname vazio não é aceite")
    @Description("Com o campo do nickname vazio, o botão Continue fica desativado e a janela não fecha.")
    public void emptyNicknameIsRejected() {
        NicknameDialog dialog = homePage.clickPlayVsRobot();
        dialog.typeNickname("");

        dialog.continueButton().shouldBe(disabled);
        dialog.dialog().shouldBe(visible);
    }
}
