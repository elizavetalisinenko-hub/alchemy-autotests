package com.alchemy.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class AlchemyGamePage {

    private static final Logger log = LoggerFactory.getLogger(AlchemyGamePage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playButton = AppiumBy.xpath("//androidx.compose.ui.platform.e1/android.view.View/android.view.View/android.view.View[2]/android.widget.Button");
    private final By hintsButton = AppiumBy.xpath("//androidx.compose.ui.platform.e1/android.view.View/android.view.View/android.view.View[1]/android.view.View[22]/android.view.View[1]/android.widget.Button");
    private final By watchAdForHint = AppiumBy.xpath("//androidx.compose.ui.platform.e1/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[2]/android.view.View[1]/android.view.View/android.widget.Button");
    private final By hintsCount = AppiumBy.xpath("//android.widget.TextView[@text=\"Hints (4)\"]");
    private final By freeHintButton = AppiumBy.xpath("//androidx.compose.ui.platform.e1/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[2]/android.view.View[2]/android.view.View/android.widget.Button");

    public AlchemyGamePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickPlayButton() {
        log.info("Нажимаем кнопку 'Играть'");
        wait.until(ExpectedConditions.elementToBeClickable(playButton)).click();
        log.info("Кнопка 'Играть' нажата");
    }

    public void clickHintsButton() {
        log.info("Нажимаем кнопку добавления подсказок");
        wait.until(ExpectedConditions.elementToBeClickable(hintsButton)).click();
        log.info("Кнопка добавления подсказок нажата");
    }

    public AlchemyGamePage getHintByWatchingAd() {
        log.info("Нажимаем кнопку 'Получить подсказку за просмотр рекламы'");
        wait.until(ExpectedConditions.elementToBeClickable(watchAdForHint)).click();
        log.info("Запрос подсказки отправлен, ожидаем завершения рекламы...");

        try {
            Thread.sleep(30000);
            log.info("Реклама завершена");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Ожидание рекламы прервано");
        }
        return this;
    }

    public void getFreeHint() {
        log.info("Нажимаем кнопку получения бесплатных подсказок");
        wait.until(ExpectedConditions.elementToBeClickable(freeHintButton)).click();
        log.info("Кнопка получения бесплатных подсказок нажата");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Ожидание прервано");
        }
    }

    public int getHintsCount() {
        log.info("Получаем количество подсказок");
        String countText = wait.until(ExpectedConditions.visibilityOfElementLocated(hintsCount)).getText();
        log.info("Текст счётчика: {}", countText);
        String digits = countText.replaceAll("\\D+", "");
        int count = digits.isEmpty() ? 0 : Integer.parseInt(digits);
        log.info("Количество подсказок: {}", count);
        return count;
    }

    public boolean isHintsCountEqualTo(int expectedCount) {
        int actualCount = getHintsCount();
        log.info("Проверка: ожидаемое количество = {}, фактическое = {}", expectedCount, actualCount);
        return actualCount == expectedCount;
    }
}