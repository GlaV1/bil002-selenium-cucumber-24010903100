package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import tr.edu.sakarya.bil002.ui.support.TarayiciYonetici;

/**
 * Tüm sayfa sınıflarının (Page Object) ortak atası.
 *
 * Bekleme stratejisi burada toplanır: hiçbir yerde Thread.sleep yok. Her eleman, kullanılmadan önce
 * WebDriverWait ile "görünür olana" ya da "tıklanabilir olana" kadar beklenir (en fazla 10 sn).
 * Eleman 1 sn'de gelirse test 1 sn bekler; sabit bekleme gibi her seferinde 10 sn kaybetmez.
 */
public abstract class BasePage {

    private static final Duration ZAMAN_ASIMI = Duration.ofSeconds(10);

    /** Sitenin her sayfasında aynı yerde duran yeşil/kırmızı bildirim kutusu. */
    private static final By BILDIRIM = By.id("flash");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = TarayiciYonetici.driver();
        this.wait = new WebDriverWait(driver, ZAMAN_ASIMI);
    }

    /** Sitenin içindeki bir yolu açar, örn. "/login". */
    protected void git(String yol) {
        driver.get(TarayiciYonetici.TEMEL_ADRES + yol);
    }

    /** Eleman ekranda görünene kadar bekler ve onu döndürür. */
    protected WebElement gorunurBekle(By konum) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    /** Eleman tıklanabilir olana kadar bekler, sonra tıklar. */
    protected void tikla(By konum) {
        wait.until(ExpectedConditions.elementToBeClickable(konum)).click();
    }

    /** Alanı temizleyip yazar. */
    protected void yaz(By konum, String metin) {
        WebElement alan = gorunurBekle(konum);
        alan.clear();
        alan.sendKeys(metin);
    }

    /** Elemanın görünen metni (görünür olmasını bekleyerek). */
    protected String metin(By konum) {
        return gorunurBekle(konum).getText().trim();
    }

    /** Eleman şu an görünüyor mu? Beklemeden bakar (DOM'da hiç yoksa da false). */
    protected boolean simdiGorunuyorMu(By konum) {
        return driver.findElements(konum).stream().anyMatch(WebElement::isDisplayed);
    }

    /**
     * Bildirim kutusunun metni. Kutunun sonunda kapatma işareti (×) olduğu için yalnızca ilk satır alınır.
     */
    public String bildirim() {
        return metin(BILDIRIM).split("\n")[0].trim();
    }

    public String mevcutAdres() {
        return driver.getCurrentUrl();
    }
}
