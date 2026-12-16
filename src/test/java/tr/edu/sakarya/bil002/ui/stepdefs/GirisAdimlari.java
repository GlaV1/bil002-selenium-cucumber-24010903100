package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.BasePage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.SecureAreaPage;

/**
 * giris.feature adımları. Burada hiç locator (By.id...) yok: her iş page sınıflarına yaptırılır.
 *
 * Not: Feature dosyası Türkçe anahtar kelimelerle (Diyelim ki / Eğer ki / O zaman) yazıldı; Cucumber adımı
 * anahtar kelimeye göre değil cümlenin metnine göre eşleştirir, bu yüzden @Given/@When/@Then yeterlidir.
 */
public class GirisAdimlari {

    private LoginPage girisSayfasi;
    private SecureAreaPage guvenliAlan;
    /** Son doğrulanan sayfa; bildirim kontrolü bu sayfa üzerinden yapılır. */
    private BasePage aktifSayfa;

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        girisSayfasi = new LoginPage().ac();
        assertEquals("Login Page", girisSayfasi.baslik());
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void bilgilerleGirisYaparsam(String kullaniciAdi, String sifre) {
        girisSayfasi.girisYap(kullaniciAdi, sifre);
    }

    @When("güvenli alan adresine doğrudan gidersem")
    public void guvenliAlanaDogrudanGidersem() {
        new SecureAreaPage().dogrudanGit();
    }

    @When("çıkış yaparsam")
    public void cikisYaparsam() {
        guvenliAlan = new SecureAreaPage();
        guvenliAlan.cikisYap();
    }

    @Then("güvenli alan sayfasını görmeliyim")
    public void guvenliAlanSayfasiniGormeliyim() {
        guvenliAlan = new SecureAreaPage();
        assertTrue(guvenliAlan.acikMi());
        assertEquals("Secure Area", guvenliAlan.baslik());
        aktifSayfa = guvenliAlan;
    }

    @Then("giriş sayfasında olmalıyım")
    public void girisSayfasindaOlmaliyim() {
        LoginPage sayfa = new LoginPage();
        assertTrue(sayfa.acikMi(), "Giriş sayfasında değiliz");
        aktifSayfa = sayfa;
    }

    @Then("{string} bildirimini görmeliyim")
    public void bildirimiGormeliyim(String beklenen) {
        assertEquals(beklenen, aktifSayfa.bildirim());
    }
}
