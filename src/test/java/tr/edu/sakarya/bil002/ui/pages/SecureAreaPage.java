package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Giriş yapıldıktan sonra açılan güvenli alan sayfası: /secure
 */
public class SecureAreaPage extends BasePage {

    public static final String YOL = "/secure";

    private static final By BASLIK = By.cssSelector("#content h2");
    private static final By CIKIS_BAGLANTISI = By.cssSelector("a[href='/logout']");

    /** Doğrudan adresle gitmeyi dener (giriş yapmadan erişim senaryosu için). */
    public void dogrudanGit() {
        git(YOL);
    }

    /** Adres /secure olana ve çıkış bağlantısı görünene kadar bekler. */
    public boolean acikMi() {
        wait.until(ExpectedConditions.urlContains(YOL));
        gorunurBekle(CIKIS_BAGLANTISI);
        return true;
    }

    public String baslik() {
        return metin(BASLIK);
    }

    public void cikisYap() {
        tikla(CIKIS_BAGLANTISI);
    }
}
