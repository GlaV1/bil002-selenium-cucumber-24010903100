package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

/**
 * Açılır menü sayfası: /dropdown
 * HTML'deki &lt;select&gt; elemanı Selenium'un Select yardımcı sınıfıyla kullanılır.
 */
public class DropdownPage extends BasePage {

    private static final By MENU = By.id("dropdown");

    public DropdownPage ac() {
        git("/dropdown");
        gorunurBekle(MENU);
        return this;
    }

    private Select menu() {
        return new Select(gorunurBekle(MENU));
    }

    public void sec(String gorunenMetin) {
        menu().selectByVisibleText(gorunenMetin);
    }

    public String seciliSecenek() {
        return menu().getFirstSelectedOption().getText().trim();
    }

    public int secenekSayisi() {
        return menu().getOptions().size();
    }
}
