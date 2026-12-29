# Telecom Test Automation Framework

[![CI](https://github.com/dadolin/telecom-test-automation-framework/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/dadolin/telecom-test-automation-framework/actions/workflows/ci.yml)

Telekom faturalama senaryolarını örnek alan, Java tabanlı uçtan uca bir test otomasyon framework'ü.
UI, API, veritabanı ve performans testlerini tek bir yapı altında toplamayı hedefler.

> **Not:** Bu proje kişisel öğrenme ve portföy amacıyla geliştirilmektedir. Herhangi bir kurumla bağlantısı yoktur.
> Yalnızca herkese açık demo sistemler ve tamamen hayali örnek veriler kullanılmaktadır.

## Kullanılan Teknolojiler

| Alan | Teknoloji                             |
|------|---------------------------------------|
| Dil / Build | Java 17, Maven                        |
| UI Otomasyon | Selenium 4 (Page Object Model)        |
| Test Çatısı | TestNG (DataProvider, gruplar, Listener) |
| BDD | Cucumber *(planlandı)*                |
| API Testleri | REST Assured *(planlandı)*            |
| Veritabanı Testleri | Oracle XE + JDBC *(planlandı)*        |
| Raporlama | Allure Report 3 (hata anında screenshot) |
| Loglama | Log4j2 (konsol + dosya)               |
| Performans | JMeter *(planlandı)*                  |
| CI/CD | GitHub Actions *(planlandı)*          |

## Test Edilen Sistemler

- **SauceDemo** (https://www.saucedemo.com): UI testleri (login, ürün sıralama)
- **Restful-Booker** (Docker, lokal): API ve performans testleri *(planlandı)*
- **Oracle XE** (Docker) + örnek faturalama şeması: abone, tarife, kullanım ve fatura doğrulama testleri *(planlandı)*

## Framework Özellikleri

- **Page Object Model:** Sayfa elemanları ve aksiyonlar test kodundan ayrı tutulur (`BasePage`, `LoginPage`, `InventoryPage`).
- **Merkezi explicit wait:** Tüm beklemeler `BasePage` içinde `WebDriverWait` ile yapılır. Implicit wait kullanılmaz.
- **Konfigürasyon yönetimi:** Tarayıcı, URL ve timeout `config.properties` dosyasından okunur. Geçersiz değerlerde varsayılan değere düşülür.
- **DriverManager:** Chrome ve Firefox desteği, test sonrası güvenli kapatma.
- **Veri odaklı test:** TestNG `@DataProvider` ile negatif login senaryoları.
- **Hata anında ekran görüntüsü:** TestNG Listener ile başarısız testlerde otomatik screenshot.

## Gereksinimler

- Java 17+
- Maven 3.8+
- Google Chrome veya Mozilla Firefox (driver'lar Selenium Manager ile otomatik indirilir)