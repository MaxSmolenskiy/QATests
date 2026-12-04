package github;


import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;

public class SelenideRepositorySearchTest {


    static {
        Configuration.browserSize = "1920x1080";
    }

    @Test
    void shouldFindSelenideRepositoryAtTheTop() {

        //открыть главную страницу
        Selenide.open("https://github.com/");
        // ввести в поле поиска selenide и нажать enter
        Selenide.$("button[aria-label='Search or jump to, type / to search']").click();
        Selenide.$("input[placeholder='Search or jump to...']").setValue("selenide").pressEnter();
        // кликнуть на первый репозиторий из списка найденных
        Selenide.$$("div[data-testid='results-list']").first().$("a[data-component='Link']").click();
        // проверка: заголовок selenide/selenide
        Selenide.$("nav[aria-label='Breadcrumbs'] li[data-index='0']").shouldHave(text("selenide"));
        Selenide.$("nav[aria-label='Breadcrumbs'] li[data-index='1']").shouldHave(text("selenide"));


        //1:13:05













        // ARRANGE
        // ACT
        // ASSERT

    }





}
