package tr.edu.sakarya.bil002.ui.support;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Tarayıcının (WebDriver) açılıp kapanmasından sorumlu tek yer.
 *
 * Her senaryo kendi temiz tarayıcısıyla başlar (Hooks.@Before açar, @After kapatır);
 * böylece bir senaryonun çerezi/oturumu diğerini etkilemez.
 *
 * Headless (görünmez) mod:
 *   mvn test                  -> tarayıcı ekranda açılır (yerelde izlemek için)
 *   mvn test -Dheadless=true  -> pencere açılmaz (CI'da)
 * CI ortam değişkeni varsa (GitHub Actions bunu kendisi tanımlar) varsayılan headless'tır.
 */
public final class TarayiciYonetici {

    /** Testlerin hedef sitesi. Tek yerde durur, sayfalar buna göre adres kurar. */
    public static final String TEMEL_ADRES = "https://the-internet.herokuapp.com";

    private static WebDriver driver;

    private TarayiciYonetici() {
    }

    public static void ac() {
        String varsayilan = System.getenv("CI") != null ? "true" : "false";
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", varsayilan));

        ChromeOptions secenekler = new ChromeOptions();
        if (headless) {
            secenekler.addArguments("--headless=new");
        }
        secenekler.addArguments("--window-size=1280,900", "--lang=en-US");

        // Sürücü (chromedriver) indirmeye gerek yok: Selenium Manager uygun sürümü kendisi bulur.
        driver = new ChromeDriver(secenekler);
        // Örtük (implicit) bekleme kullanmıyoruz; tüm beklemeler açık (WebDriverWait) ve BasePage'de.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    public static WebDriver driver() {
        if (driver == null) {
            throw new IllegalStateException("Tarayıcı açılmamış: Hooks.@Before çalışmadı mı?");
        }
        return driver;
    }

    public static void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
