package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;

/**
 * Giriş sayfası: /login
 * Bu sayfanın tüm locator'ları (eleman adresleri) yalnızca burada durur.
 */
public class LoginPage extends BasePage {

    public static final String YOL = "/login";

    private static final By KULLANICI_ADI = By.id("username");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_DUGMESI = By.cssSelector("#login button[type='submit']");
    private static final By BASLIK = By.cssSelector("#content h2");

    public LoginPage ac() {
        git(YOL);
        gorunurBekle(KULLANICI_ADI);
        return this;
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_DUGMESI);
    }

    public String baslik() {
        return metin(BASLIK);
    }

    /** Sayfanın gerçekten giriş sayfası olduğunu, form görünür olana kadar bekleyerek anlar. */
    public boolean acikMi() {
        gorunurBekle(GIRIS_DUGMESI);
        return mevcutAdres().endsWith(YOL);
    }
}
