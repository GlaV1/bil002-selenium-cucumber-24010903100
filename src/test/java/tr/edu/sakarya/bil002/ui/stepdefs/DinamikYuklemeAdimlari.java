package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.DynamicLoadingPage;

/** dinamik_yukleme.feature adımları. */
public class DinamikYuklemeAdimlari {

    private DynamicLoadingPage sayfa;

    @Given("dinamik yükleme sayfasının {int}. örneğini açtım")
    public void ornegiActim(int ornekNo) {
        sayfa = new DynamicLoadingPage().ac(ornekNo);
    }

    @When("başlat düğmesine basarsam")
    public void baslatDugmesineBasarsam() {
        sayfa.baslat();
    }

    @Then("yükleme bittiğinde {string} metnini görmeliyim")
    public void yuklemeBittigindeMetniGormeliyim(String beklenen) {
        assertEquals(beklenen, sayfa.sonucuBekleVeOku());
    }

    @Then("sonuç metni henüz görünmemeli")
    public void sonucMetniHenuzGorunmemeli() {
        assertFalse(sayfa.sonucSimdiGorunuyorMu(), "Başlat'a basılmadan sonuç görünüyor");
    }

    @Then("sonuç metni sayfada gizli olarak bulunmalı")
    public void sonucMetniGizliBulunmali() {
        assertTrue(sayfa.sonucDomdaVarMi(), "1. örnekte metin baştan DOM'da olmalı");
    }

    @Then("sonuç metni sayfada hiç bulunmamalı")
    public void sonucMetniHicBulunmamali() {
        assertFalse(sayfa.sonucDomdaVarMi(), "2. örnekte metin yükleme bitmeden DOM'da olmamalı");
    }
}
