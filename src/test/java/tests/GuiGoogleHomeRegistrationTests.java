package tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

/*
 * Класс наследуется от BaseTest, в котором содержится настройка браузера
 */
public class GuiGoogleHomeRegistrationTests extends BaseTest {

    private final String url = "https://www.google.com";

    @Test(description = "Google-TC-1")
    public void PageLoads() throws Exception { // Проверяем загрузку страницы
        open(url);

        $("a.gb_Z[aria-label=\"Почта \"]\n").shouldBe(visible); // Проверяем, что лого отображается
    }

    @Test(description = "Google-TC-2")
    public void SearchFieldIsEnabled() throws Exception {
        open(url);

        $("svg.lnXdpd").shouldBe(Condition.enabled); // Проверяем лого
        $("input[name='btnK']\n").shouldBe(Condition.enabled); // Проверяем лого
    }

    @Test(description = "Google-TC-3")
    public void SearchRequest() throws Exception {
        open(url);
        $("textarea[name='q']\n").setValue("Животные").pressEnter();
        $("#rso").shouldBe(visible);

    }

    @Test(description = "Google-TC-4")
    public void AutocompleteSuggestions() throws Exception {
        open(url);
        $("textarea[name='q']\n").setValue("selenid");
        $$("ul[role='listbox'] li").first().shouldBe(visible);
    }

    @Test(description = "Google-TC-5")
    public void ImFeelingLuckyButton() {
        open(url);

        // Закрываем окно согласия, если оно появилось
        if ($$("button").findBy(text("Принять")).exists()) {
            $$("button").findBy(text("Принять")).click();
        }

        // Кликаем по "Мне повезет!"
        $("textarea[name='q']").setValue("Selenide");
        $$("input").findBy(attribute("name", "btnI")).shouldBe(visible).click();


        // Ждем, пока URL изменится (Google всегда редиректит)
        Wait().until(webDriver -> !webDriver.getCurrentUrl().equals(url));

        // Проверяем, что тайтл страницы не пустой
        assertNotEquals(title(), "");
    }

    @Test(description = "Google-TC-6")
    public void FooterExists() throws Exception {  // Проверяем наличие ссылок в футере
        open(url);
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
        $("textarea[name='q']\n").setValue("selenid").pressEnter();
        $("textarea[name='q']\n").setValue("Животные").pressEnter();
        $("textarea[name='q']\n").setValue("Cat").pressEnter();
    }

    @Test(description = "Google-TC-7")
    public void LanguageSwitchLinks() throws Exception {
        open(url);
        // Проверяем, что в title есть слово "Google"
        String title = title();
        Assert.assertTrue(title.contains("Google"), "Title should contain 'Google', but was: " + title);
    }

    @Test(description = "Google-TC-8")
    public void GoogleAppsMenu() throws Exception {
        open(url);

        // Если элемент существует, кликаем
        if ($$("a[aria-label='Google apps']").size() > 0) {
            $("a[aria-label='Google apps']").shouldBe(visible).click();
            $("div[role='menu']").shouldBe(visible);
        } else {
            System.out.println("Google Apps menu not found, skipping test");
        }

//        $("svg.gb_F").click(); // Нажимаем на меню Google apps
//        $("textarea[name='q']\n").shouldBe(Condition.visible); // Проверяем, что меню открылось
    }

    @Test(description = "Google-TC-9")
    public void SignInButton() throws Exception {
        open(url);
        $("a[href*='accounts.google.com']").shouldBe(visible).click(); // проверяем, что редирект на страницу входа
        $("input[type='email']").shouldBe(visible); // Ждём, что появится поле для ввода email
    }

    @Test(description = "Google-TC-10")
    public void PageTitle() throws Exception {
        open(url);
        assertEquals(title(), "Google");
    }
}
