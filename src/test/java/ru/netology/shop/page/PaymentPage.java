package ru.netology.shop.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import ru.netology.shop.data.DataHelper.CardInfo;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class PaymentPage {

    private final SelenideElement cardNumber =
            $("[placeholder='0000 0000 0000 0000']");

    private final SelenideElement month =
            $("input[maxlength='2'][placeholder='08']");

    private final SelenideElement year =
            $("input[maxlength='2'][placeholder='22']");

    private final SelenideElement holder =
            $$("input.input__control").get(3);

    private final SelenideElement cvc =
            $("input[maxlength='3'][placeholder='999']");

    private final SelenideElement continueButton =
            $("form button.button_view_extra");

    public PaymentPage() {
        open("http://localhost:8080");

        $("button").shouldHave(Condition.exactText("Купить")).click();

        $("[placeholder='0000 0000 0000 0000']").shouldBe(visible);
    }

    public void fillForm(CardInfo card) {
        cardNumber.setValue(card.getNumber());
        month.setValue(card.getMonth());
        year.setValue(card.getYear());
        holder.setValue(card.getHolder());
        cvc.setValue(card.getCvc());
    }

    public void submit() {
        continueButton.click();
        System.out.println("Clicked continue button, URL = " + WebDriverRunner.url());
    }

    public void shouldShowApproved() {
        System.out.println("Notification HTML: " + $(".notification_status_ok").getAttribute("outerHTML"));
        $(".notification_status_ok .notification__content")
                .shouldHave(Condition.innerText("Операция одобрена Банком."),
                        Duration.ofSeconds(15));
    }

    public void shouldShowDeclined() {
        System.out.println("Declined Notification HTML: " + $(".notification_status_error").getAttribute("outerHTML"));
        $(".notification_status_error .notification__content")
                .shouldHave(Condition.innerText("Ошибка! Банк отказал в проведении операции."),
                        Duration.ofSeconds(15));
    }
}