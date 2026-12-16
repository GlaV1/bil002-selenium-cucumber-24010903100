package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Dinamik yükleme sayfası: /dynamic_loading/1 ve /dynamic_loading/2
 *
 * "Start" düğmesine basınca birkaç saniyelik bir yükleme çubuğu çıkar, sonra "Hello World!" görünür.
 *   1. örnek: metin baştan sayfada vardır ama GİZLİDİR (display:none).
 *   2. örnek: metin baştan sayfada YOKTUR, yükleme bitince eklenir.
 * Sabit bekleme (Thread.sleep) burada ya gereksiz yavaşlık ya da rastgele kırmızı test demektir;
 * bu yüzden açık bekleme (WebDriverWait) ile "görünür olana kadar" bekliyoruz.
 */
public class DynamicLoadingPage extends BasePage {

    private static final By BASLAT_DUGMESI = By.cssSelector("#start button");
    private static final By YUKLENIYOR = By.id("loading");
    private static final By SONUC = By.cssSelector("#finish h4");

    public DynamicLoadingPage ac(int ornekNo) {
        git("/dynamic_loading/" + ornekNo);
        gorunurBekle(BASLAT_DUGMESI);
        return this;
    }

    public void baslat() {
        tikla(BASLAT_DUGMESI);
    }

    /** Önce yükleme çubuğunun kaybolmasını, sonra sonucun görünmesini bekler. */
    public String sonucuBekleVeOku() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(YUKLENIYOR));
        return metin(SONUC);
    }

    /** Sonuç metni şu an (beklemeden) görünüyor mu? */
    public boolean sonucSimdiGorunuyorMu() {
        return simdiGorunuyorMu(SONUC);
    }

    /** Sonuç elemanı sayfanın kodunda (DOM) var mı? Görünür olması gerekmez. */
    public boolean sonucDomdaVarMi() {
        return !driver.findElements(SONUC).isEmpty();
    }
}
