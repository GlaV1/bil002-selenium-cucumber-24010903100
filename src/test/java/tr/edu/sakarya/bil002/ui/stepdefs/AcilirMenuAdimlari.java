package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.DropdownPage;

/** acilir_menu.feature adımları. */
public class AcilirMenuAdimlari {

    private DropdownPage sayfa;

    @Given("açılır menü sayfasındayım")
    public void acilirMenuSayfasindayim() {
        sayfa = new DropdownPage().ac();
    }

    @When("menüden {string} seçeneğini seçersem")
    public void menudenSecersem(String secenek) {
        sayfa.sec(secenek);
    }

    @Then("seçili seçenek {string} olmalı")
    public void seciliSecenekOlmali(String beklenen) {
        assertEquals(beklenen, sayfa.seciliSecenek());
    }

    @Then("menüde {int} seçenek bulunmalı")
    public void menudeSecenekBulunmali(int beklenen) {
        assertEquals(beklenen, sayfa.secenekSayisi());
    }
}
