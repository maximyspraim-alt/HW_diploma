package ru.netology.shop.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.shop.data.DataHelper;
import ru.netology.shop.data.DbHelper;
import ru.netology.shop.page.PaymentPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaymentTest {

    private PaymentPage page;

    @BeforeAll
    static void setUpAll() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @BeforeEach
    void setUp() {
        DbHelper.cleanDatabase();
        page = new PaymentPage();
    }

    @AfterEach
    void tearDown() {
        DbHelper.cleanDatabase();
    }

    @Test
    void shouldApprovePayment() {
        page.fillForm(DataHelper.getApprovedCard());
        page.submit();
        page.shouldShowApproved();

        String status = DbHelper.getLastPaymentStatus();
        assertEquals("APPROVED", status, "Статус последней оплаты должен быть APPROVED");
    }

    @Test
    void shouldDeclinePayment() {
        page.fillForm(DataHelper.getDeclinedCard());
        page.submit();
        page.shouldShowDeclined();

        String status = DbHelper.getLastPaymentStatus();
        assertEquals("DECLINED", status, "Статус последней оплаты должен быть DECLINED");
    }
}