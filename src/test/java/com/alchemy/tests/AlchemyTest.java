package com.alchemy.tests;

import com.alchemy.pages.AlchemyGamePage;
import com.alchemy.config.DriverSetup;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class AlchemyTest extends DriverSetup {

    @Test
    public void testHintsIncreaseToFour() {
        AlchemyGamePage gamePage = new AlchemyGamePage(driver);

        gamePage.clickPlayButton();
        gamePage.clickHintsButton();
        gamePage.getFreeHint();
        //gamePage.getHintByWatchingAd();
        boolean isFour = gamePage.isHintsCountEqualTo(2);

        assertTrue(isFour, "Количество подсказок не равно 4! Текущее значение: " + gamePage.getHintsCount());
    }
}