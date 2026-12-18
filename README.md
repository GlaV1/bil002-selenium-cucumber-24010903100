# BIL 002 Dönem Projesi — Kısım 2: Selenium + Cucumber

[![UI Testleri](https://github.com/GlaV1/bil002-selenium-cucumber-24010903100/actions/workflows/ui-testleri.yml/badge.svg)](https://github.com/GlaV1/bil002-selenium-cucumber-24010903100/actions/workflows/ui-testleri.yml)

**Öğrenci:** Serhat Ay (24010903100)
**Kısım 1 reposu (BankAccount API):** https://github.com/GlaV1/bil002-bankaccount-24010903100

Selenium WebDriver ile gerçek bir tarayıcıyı süren, senaryoları Cucumber/Gherkin (Türkçe) ile yazılmış
uçtan uca (E2E) web arayüzü testleri. Page Object Model (POM) kullanılır, tüm beklemeler açık beklemedir
(`WebDriverWait`), `Thread.sleep` yoktur.

## Test edilen site

**https://the-internet.herokuapp.com**: test otomasyonu alıştırması için yapılmış, herkese açık ve kararlı
bir site. Seçme nedenleri:

- Otomasyona açıktır; CAPTCHA, 2FA veya ödeme yoktur. Giriş için yalnızca sitenin kendi demo hesabı
  (`tomsmith` / `SuperSecretPassword!`, giriş sayfasında yazılı) kullanılır.
- **Dynamic Loading** sayfaları, içeriği geç gelen bir arayüzü kararlı test etmeyi (açık bekleme)
  doğrudan göstermeye uygundur.
- Birbirinden farklı işlevler sunar: form ile giriş/oturum, dinamik içerik, açılır menü.

## Test edilen akışlar

| Feature dosyası | Sayfa(lar) | Senaryo | Pozitif / Negatif | Scenario Outline |
|---|---|---:|---|---|
| `giris.feature` | `/login`, `/secure` | 4 (8 çalıştırma) | 2 pozitif, 6 negatif | ✔ (5 geçersiz giriş) |
| `dinamik_yukleme.feature` | `/dynamic_loading/1`, `/2` | 3 (4 çalıştırma) | 2 pozitif, 2 negatif | ✔ (2 örnek) |
| `acilir_menu.feature` | `/dropdown` | 3 (4 çalıştırma) | 4 pozitif | ✔ (2 seçenek) |
| **Toplam** | 5 sayfa, 3 işlev | **10 (16 çalıştırma)** | | **3** |

## Proje yapısı

```
src/test/
├── java/tr/edu/sakarya/bil002/ui/
│   ├── pages/        Page Object sınıfları: BasePage, LoginPage, SecureAreaPage, DynamicLoadingPage, DropdownPage
│   ├── stepdefs/     Adım tanımları (GirisAdimlari, DinamikYuklemeAdimlari, AcilirMenuAdimlari) + Hooks
│   ├── runner/       CucumberTestRunner (JUnit 5 @Suite)
│   └── support/      TarayiciYonetici (Chrome'u açar/kapatır, headless ayarı)
└── resources/features/   giris.feature, dinamik_yukleme.feature, acilir_menu.feature
```

- **Page Object Model:** Locator'lar (`By.id(...)`) yalnızca `pages/` altındaki sınıflardadır. Adım
  tanımları sayfa metotlarını çağırır (`girisSayfasi.girisYap(ad, sifre)`), doğrudan `findElement` yapmaz.
- **Bekleme:** `BasePage` her elemanı kullanmadan önce `WebDriverWait` + `ExpectedConditions` ile görünür
  ya da tıklanabilir olana kadar bekler (en fazla 10 sn). Örtük bekleme (implicit wait) kapalıdır.
- **Kancalar (`Hooks`):** Her senaryo kendi temiz tarayıcısıyla başlar. Senaryo başarısız olursa ekran
  görüntüsü alınıp Cucumber raporuna eklenir ve `target/ekran-goruntuleri/` altına kaydedilir.

## Çalıştırma

Gerekenler: Java 17, Maven 3.8+, Google Chrome. Sürücü (chromedriver) indirmeye gerek yoktur;
Selenium Manager uygun sürümü kendisi bulur.

```bash
mvn test                   # tarayıcı ekranda açılır, testleri izleyebilirsiniz
mvn test -Dheadless=true   # pencere açılmadan (CI'da varsayılan budur)
```

Çıktılar:
- Konsolda her adımın sonucu (Cucumber `pretty` çıktısı)
- `target/cucumber.html`: Cucumber HTML raporu (bir kopyası `docs/cucumber-raporu.html`)
- `target/ekran-goruntuleri/`: yalnızca başarısız senaryo olursa

## Sürekli entegrasyon

`.github/workflows/ui-testleri.yml` her push'ta testleri GitHub Actions üzerinde headless Chrome ile
çalıştırır ve Cucumber raporunu artefakt olarak yükler.
