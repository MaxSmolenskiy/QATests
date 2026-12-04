package github;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class BestContributorToSelenideTest {

    static {
        Configuration.browserSize = "1920x1080";
    }

    @Test
    void solntsevShouldBeTheTopContributor(){
        //открыть страницу репозитория селенида
        open("https://github.com/selenide/selenide");
        //подвести мышку к первому аватару из блока contributors (hover() - это поднесение мышки)

        $(".borderGrid__VCnF9i").$(byText("Contributors")).ancestor(".sidebarSection__oqw6Y8")
                .$$("ul li ").first().hover();
        sleep(5000);

        //проверка: во всплывающем окне есть текст Андрей Солнцев
        $$(".Popover").findBy(visible).shouldHave(text("Andrei Solntsev"));
        //2:08:43
    }

}
