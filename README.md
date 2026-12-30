# Test Automation Framework

[![CI](https://github.com/dadolin/test-automation-framework/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/dadolin/test-automation-framework/actions/workflows/ci.yml)

Java tabanlı uçtan uca bir test otomasyon framework'ü.
UI, API, veritabanı ve performans testlerini tek bir projede toplar.

> **Not:** Bu proje kişisel öğrenme ve portföy amacıyla geliştirilmektedir. Herhangi bir kurumla bağlantısı yoktur.
> Yalnızca herkese açık demo sistemler ve tamamen hayali örnek veriler kullanılmaktadır.

## Kullanılan Teknolojiler

| Alan | Teknoloji |
|------|-----------|
| Dil / Build | Java 25, Maven Wrapper (Maven 3.9.9) |
| UI otomasyon | Selenium 4 (Page Object Model) |
| Test çatısı | TestNG (DataProvider, gruplar, Listener, paralel koşum) |
| BDD | Cucumber 7 (Türkçe adımlar, Data Table, PicoContainer) |
| API testleri | REST Assured 7, Jackson, JSON Schema |
| Veritabanı testleri | JDBC, H2 (Oracle uyumluluk modu) |
| Performans | JMeter 5.6.3 (load, stress, spike) |
| Raporlama | Allure Report 3 (hata anında ekran görüntüsü) |
| Loglama | Log4j2 (konsol + dosya) |
| CI | GitHub Actions |

## Test Edilen Sistemler

| Sistem | Ne test ediliyor? |
|--------|-------------------|
| [SauceDemo](https://www.saucedemo.com) | Giriş, ürün listesi, sepet (UI) |
| [Restful-Booker](https://github.com/mwinteringham/restful-booker) (lokal) | Rezervasyon API'si, performans testleri |
| Örnek faturalama şeması (H2, bellekte) | Müşteri, fatura ve fatura kalemi tutarlılığı |

## Proje Yapısı

```text
src/main/java/com/seda/framework
  config/      ayar okuma (ConfigReader)
  driver/      tarayıcı yönetimi (DriverManager, ThreadLocal)
  pages/       sayfa sınıfları (Page Object Model)
src/test/java/com/seda
  api/         istek/cevap modelleri ve API istemcisi
  runners/     Cucumber runner
  stepdefs/    Cucumber adımları ve Hooks
  tests/       ui, api ve db testleri
src/test/jmeter      JMeter planı
src/test/resources   testng.xml, config.properties, feature dosyaları, SQL, JSON şeması
docs                 test planı, RTM
```

## Gereksinimler

- Java 25 (JDK)
- Google Chrome (driver, Selenium Manager ile otomatik indirilir)
- API testleri için Docker veya Node.js
- Performans testleri için Apache JMeter 5.6.3

Maven kurmak gerekmez, Maven Wrapper gerekli sürümü kendisi indirir.

## Testleri Çalıştırma

Komutlar Windows PowerShell içindir. Linux ve macOS'ta `.\mvnw.cmd` yerine `./mvnw` yazılır.

**1. Restful-Booker'ı başlat** (API testleri `localhost:3001` adresini kullanır):

```powershell
docker run --rm -p 3001:3001 mwinteringham/restfulbooker:latest
```

Docker yoksa Node.js ile:

```powershell
git clone https://github.com/mwinteringham/restful-booker.git
cd restful-booker
npm.cmd install
npm.cmd start
```

**2. Testleri koş:**

| Amaç | Komut |
|------|-------|
| Tüm testler | `.\mvnw.cmd clean test` |
| Yalnızca smoke | `.\mvnw.cmd clean test "-Dgroups=smoke"` |
| Yalnızca API | `.\mvnw.cmd clean test "-Dgroups=api"` |
| Yalnızca veritabanı | `.\mvnw.cmd clean test "-Dgroups=db"` |
| Tek gereksinimin senaryoları | `.\mvnw.cmd test "-Dtest=CucumberRunner" "-Dcucumber.filter.tags=@REQ-LOG-03"` |
| Bilinen hatayı gösteren test dahil fatura testleri | `.\mvnw.cmd test "-Dtest=InvoiceDbTest"` |

Son komutta bir testin kalması beklenir (BUG-001). Bu test `known-bug` grubundadır ve ana koşuya girmez.

**3. Allure raporunu aç:**

```powershell
.\mvnw.cmd allure:serve
```

## Performans Testleri

Tek bir JMeter planı load, stress ve spike için kullanılır. Yük, komut satırındaki parametrelerle değişir:

| Parametre | Anlamı | Varsayılan |
|-----------|--------|------------|
| `users` | Kullanıcı (thread) sayısı | 10 |
| `rampup` | Kullanıcıların kaç saniyede devreye gireceği | 5 |
| `loops` | Her kullanıcının tekrar sayısı | 20 |
| `think` | İstekler arası bekleme (ms) | 1000 |

```powershell
jmeter.bat -n -t src\test\jmeter\booking-load.jmx "-Jusers=100" "-Jrampup=2" "-Jloops=50" "-Jthink=100" -l target\jmeter\sonuc.jtl -e -o target\jmeter\rapor
```

Aynı komutu tekrar koşmadan önce `target\jmeter` klasörünü sil. JMeter dolu rapor klasörünün üzerine yazmaz.
Yük testi yalnızca lokal Restful-Booker'a yapılır, herkese açık sitelere yapılmaz.

## CI

`main` dalına her push'ta ve her pull request'te GitHub Actions, smoke testlerini (1 UI + 8 API) koşar.
Raporlar, loglar ve ekran görüntüleri 7 gün boyunca artifact olarak saklanır.

## Framework Özellikleri

- **Page Object Model:** Sayfa elemanları ve aksiyonlar test kodundan ayrıdır.
- **Explicit wait:** Beklemeler `BasePage` içinde `WebDriverWait` ile yapılır, implicit wait kullanılmaz.
- **Paralel koşum:** Her thread kendi tarayıcısını kullanır (`ThreadLocal<WebDriver>`).
- **Konfigürasyon:** Tarayıcı, adresler, timeout ve headless ayarı `config.properties` dosyasındadır.
- **Veri odaklı test:** TestNG `@DataProvider` ve Cucumber `Examples` tabloları.
- **Hata anında ekran görüntüsü:** Listener, kalan UI testlerinde görüntüyü Allure raporuna ekler.
- **İzlenebilirlik:** Test ve gereksinim bağlantıları RTM'de tutulur.

## Dokümanlar

- [Test planı](docs/test-plan.md) (ISO/IEC/IEEE 29119-3 yapısında)
- [Gereksinim İzlenebilirlik Matrisi (RTM)](docs/rtm.xlsx)
- [Hata raporu: BUG-001](docs/bug-report-BUG-001.md)
- [Test özet raporu](docs/test-summary-report.md)

## Bilinen Sınırlar

- Ödeme (checkout), çıkış (logout) ve sepetten ürün çıkarma testleri henüz yazılmadı.
- Sıralama testi yalnızca seçilen seçeneği doğrular, fiyatların gerçekten sıralandığını doğrulamaz.
- Veritabanı testleri gerçek Oracle yerine H2'nin Oracle uyumluluk modunda koşar.
- `tests/ui` altındaki bazı sınıflar öğrenme çalışmasıdır ve `testng.xml` içinde yer almaz.
