package firsttests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class PracticeFormTest {

    @BeforeAll
    static void beforeAll() {
        Configuration.browserSize = "1920x1080";

    }

    @Test
    void formTest() {
        open("https://demoqa.com/automation-practice-form");
        $(".text-center").shouldHave(text("Practice Form"));
        $("#firstName").setValue("Max");
        $("#lastName").setValue("Smolenskii");
        $("#userEmail").setValue("ivanchenko97@gmail.ru");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("8800555353");
        $("#dateOfBirthInput").setValue("28 Sep 1996").pressEnter();
        $("#subjectsInput").setValue("Maths").pressEnter();
        $("#hobbies-checkbox-1").click();
        $("#uploadPicture").uploadFromClasspath("Cat03.jpg");
        $("#currentAddress").setValue("Planet Earth");
        $("#react-select-3-input").click();
        $("#react-select-3-option-0").click();
        $("#react-select-4-input").click();
        $("#react-select-4-option-0").click();
        $("#submit").click();
        $(".modal-body").shouldBe(visible);
        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        $$("table tr td").findBy(text("Subjects")).sibling(0).shouldNotBe(empty);


    }

}
