package github.homework;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;


public class SortAssertionTest {

    @Test
    void exampleOfCodeInSoftAssertions() {

//Откройте страницу Selenide в Github
        Selenide.open("https://github.com/selenide/selenide");
//Перейдите в раздел Wiki проекта
        $(byText("Wiki")).click();

//Убедитесь, что в списке страниц (Pages) есть страница SoftAssertions
        $$("ul li a").findBy(text("Soft assertions")).shouldBe(visible).click();

//Откройте страницу SoftAssertions, проверьте что внутри есть пример кода для JUnit5
        $$("h4").findBy(text("Using JUnit5 extend test class:")).shouldBe(visible);


    }
}
