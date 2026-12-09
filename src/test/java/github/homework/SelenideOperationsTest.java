package github.homework;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.codeborne.selenide.Configuration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.DragAndDropOptions.to;
import static com.codeborne.selenide.Selenide.*;

public class SelenideOperationsTest {

    static {
        Configuration.browserSize = "1920x1080";
    }

    @Test
    void GitHubAndOtherExercises() {
        Selenide.open("https://github.com/");
        $$("button")
                .findBy(text("Businesses"))
                .hover();
        $$("a").findBy(text("Enterprises")).click();
        Assertions.assertEquals("GitHub Enterprise - Secure AI development at scale - GitHub · GitHub", title());


    }

    @Test
    void DragAndDropExercises1(){
        Selenide.open("https://the-internet.herokuapp.com/drag_and_drop");
        actions().moveToElement($("header").shouldHave(text("A"))).clickAndHold().moveToElement($("div[id = 'column-b']")).release().perform();
        $("header").shouldHave(text("B"));
    }

    @Test
    void DragAndDropExercises2(){
        Selenide.open("https://the-internet.herokuapp.com/drag_and_drop");
        $("header").shouldHave(text("A")).dragAndDrop((to("div[id = 'column-b']")));
        $("header").shouldHave(text("B"));
    }

}
