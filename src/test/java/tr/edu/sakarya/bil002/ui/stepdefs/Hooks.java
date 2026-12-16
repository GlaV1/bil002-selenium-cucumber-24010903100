package tr.edu.sakarya.bil002.ui.stepdefs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import tr.edu.sakarya.bil002.ui.support.TarayiciYonetici;

/**
 * Kancalar: her senaryodan önce ve sonra otomatik çalışır.
 */
public class Hooks {

    @Before
    public void tarayiciyiAc() {
        TarayiciYonetici.ac();
    }

    /**
     * Senaryo başarısız olduysa ekran görüntüsü alınır: hem Cucumber HTML raporuna eklenir hem de
     * target/ekran-goruntuleri/ altına kaydedilir. Sonra tarayıcı her durumda kapatılır.
     */
    @After
    public void kapatVeGerekirseEkranGoruntusuAl(Scenario senaryo) throws IOException {
        try {
            if (senaryo.isFailed()) {
                byte[] png = ((TakesScreenshot) TarayiciYonetici.driver()).getScreenshotAs(OutputType.BYTES);
                senaryo.attach(png, "image/png", senaryo.getName());
                Path klasor = Path.of("target", "ekran-goruntuleri");
                Files.createDirectories(klasor);
                String dosya = senaryo.getName().replaceAll("[^A-Za-z0-9çğıöşüÇĞİÖŞÜ]+", "_") + ".png";
                Files.write(klasor.resolve(dosya), png);
            }
        } finally {
            TarayiciYonetici.kapat();
        }
    }
}
