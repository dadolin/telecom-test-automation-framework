# Test Planı: SauceDemo Web Uygulaması

> Yapı: **ISO/IEC/IEEE 29119-3:2021**, "Test Plan" dokümanı. Eski karşılığı IEEE 829 Test Plan.

| Alan | Değer |
|---|---|
| Doküman No | TP-SD-001 |
| Sürüm | 0.4 |
| Hazırlayan | Seda K. |
| Onaylayan | (Proje yöneticisi, örnek) |
| Tarih | 30.12.2026 |

## Değişiklik Geçmişi
| Sürüm | Tarih | Değişiklik | Yazan |
|---|---|---|---|
| 0.1 | 18.12.2026 | İlk taslak | Seda K. |
| 0.2 | 18.12.2026 | Risk kaydı, varsayımlar, askıya alma kriterleri tamamlandı | Seda K. |
| 0.3 | 18.12.2026 | Risk kaydına gereksinim/sahip/durum sütunları, 5.2a Otomasyon Yaklaşımı eklendi | Seda K. |
| 0.4 | 30.12.2026 | Framework adı `test-automation-framework` olarak güncellendi | Seda K. |

---

## 1. Giriş

### 1.1 Amaç
Bu plan, SauceDemo web uygulamasının (https://www.saucedemo.com) fonksiyonel ve otomasyon testlerinin
**neyi, nasıl, kim tarafından, ne zaman ve hangi kriterle** test edileceğini tanımlar.

### 1.2 Referanslar
| No | Doküman |
|---|---|
| R1 | ISO/IEC/IEEE 29119-2 (test süreçleri), 29119-3 (dokümantasyon), 29119-4 (teknikler) |
| R2 | ISO/IEC 25010:2023 (ürün kalite modeli) |
| R3 | SauceDemo gereksinim listesi (`docs/rtm.xlsx`, "Gereksinimler" sayfası) |
| R4 | Gereksinim İzlenebilirlik Matrisi (`docs/rtm.xlsx`) |

### 1.3 Terimler
| Terim | Anlamı |
|---|---|
| SUT | System Under Test, test edilen sistem |
| RTM | Requirements Traceability Matrix |
| Smoke | Build'in test edilebilir olduğunu gösteren kısa, kritik test seti |
| Regresyon | Değişiklik sonrası eski işlevlerin bozulmadığını gösteren test seti |

---

## 2. Test Bağlamı

### 2.1 Test Öğeleri (Test Items)
| Öğe | Sürüm / Ortam |
|---|---|
| SauceDemo web arayüzü | Canlı demo sürümü (sürüm numarası yayınlanmıyor) |
| Test otomasyon framework'ü | `test-automation-framework`, main dalı |

### 2.2 Kapsam
**Kapsam içi (In scope):**
| Özellik | Gereksinim grubu |
|---|---|
| Giriş (login) / çıkış (logout) | REQ-LOG-xx |
| Ürün listeleme ve sıralama | REQ-INV-xx |
| Sepete ekleme / çıkarma | REQ-CART-xx |
| Ödeme akışı (checkout) | REQ-CHK-xx |

**Kapsam dışı (Out of scope) ve nedeni:**
| Özellik | Neden |
|---|---|
| Gerçek ödeme / ödeme sağlayıcı entegrasyonu | Demo sistemde gerçek ödeme yok |
| Yük / stres testi | SauceDemo üçüncü taraf sistemi; yük testi Restful-Booker (lokal Docker) üzerinde ayrı planlanacak |
| Mobil tarayıcılar | Bu sürümde yalnızca masaüstü Chrome ve Firefox |

### 2.3 Varsayımlar ve Kısıtlar
- SauceDemo erişilebilir durumdadır; kesinti test sonucunu değil test ortamını etkiler.
- Test kullanıcıları ve parolaları SauceDemo giriş sayfasında herkese açık olarak verilir. Gerçek kişisel veri kullanılmaz.
- Testler yalnızca masaüstü Chrome ve Firefox tarayıcılarında, test anındaki güncel kararlı sürümlerde koşulur. Koşulan sürümler test raporuna yazılır.

### 2.4 Paydaşlar
| Rol | Sorumluluk |
|---|---|
| Test mühendisi | Plan, test tasarımı, otomasyon, raporlama |
| Geliştirici (örnek) | Hata düzeltme |
| Ürün sahibi (örnek) | Gereksinim netleştirme, kabul |

---

## 3. İletişim
| Ne | Kanal | Sıklık |
|---|---|---|
| Hata kayıtları | GitHub Issues (`bug` etiketi) | Bulunduğunda |
| Test koşum sonuçları | CI raporu (ileride Allure) | Her push'ta |
| Test durumu özeti | Test Özet Raporu | Sprint/iterasyon sonunda |

---

## 4. Risk Kaydı (Risk Register)
> Risk = Olasılık x Etki (1-3). Skor yüksekse o alana daha çok test ve daha erken test.

### 4.1 Ürün Riskleri
| ID | Risk | Olasılık | Etki | Skor | Azaltma (test cevabı) | İlgili Gereksinim | Sahibi | Durum |
|---|---|---|---|---|---|---|---|---|
| PR-01 | Geçerli kullanıcı giriş yapamaz | 1 | 3 | 3 | Smoke setinde, her koşumda | REQ-LOG-01 | Seda K. | Açık |
| PR-02 | Kilitli kullanıcı (`locked_out_user`) giriş yapabilir | 1 | 3 | 3 | Negatif login testi | REQ-LOG-03 | Seda K. | Açık |
| PR-03 | Checkout'ta toplam tutar yanlış hesaplanır | 2 | 3 | **6** | Sınır değer + karar tablosu, regresyonda her zaman | REQ-CHK-02, REQ-CHK-03 | Seda K. | Açık |
| PR-04 | Sepete ekleme bazı ürünlerde çalışmaz, kullanıcı birden fazla ürün ekleyemez (`problem_user` ile gözlendi) | 2 | 3 | **6** | Her ürün için sepete ekleme testi (DataProvider), smoke + her regresyonda | REQ-CART-01, REQ-CART-02 | Seda K. | Gerçekleşti (problem_user) |
| PR-05 | Geçersiz kimlik bilgisiyle sisteme giriş yapılabilir (güvenlik) | 1 | 3 | 3 | Negatif login testleri (denklik sınıfları), regresyonda | REQ-LOG-02, REQ-LOG-04 | Seda K. | Açık |

> Durum: Açık (izleniyor) / Azaltıldı (testleri geçti) / Gerçekleşti (hata bulundu, BUG-xxx) / Kapandı.
> Olasılık: 1 düşük, 2 orta, 3 yüksek. Etki: 1 kozmetik, 2 işlev kısmen etkilenir (geçici çözüm var), 3 işlev kullanılamaz / güvenlik / para kaybı.

### 4.2 Proje Riskleri
| ID | Risk | Azaltma |
|---|---|---|
| PJ-01 | SauceDemo kesintisi testleri durdurur | Askıya alma kriteri (5.6), tekrar koşum |
| PJ-02 | Tarayıcı/driver sürüm uyumsuzluğu | Selenium Manager, CI'da sabit tarayıcı sürümü |
| PJ-03 | Flaky (kararsız) testler güveni düşürür | Explicit wait, ThreadLocal driver, tekrar eden fail'lerin kök neden analizi |

---

## 5. Test Stratejisi

### 5.1 Test Seviyeleri ve Türleri
| Seviye / Tür | ISO 25010 karakteristiği | Araç |
|---|---|---|
| Sistem testi, fonksiyonel (UI) | İşlevsel uygunluk | Selenium + TestNG |
| Smoke | İşlevsel uygunluk | TestNG `smoke` grubu |
| Regresyon | İşlevsel uygunluk, güvenilirlik | TestNG `regression` grubu |
| Çapraz tarayıcı | Uyumluluk / esneklik | Chrome, Firefox |
| Kabul kriteri senaryoları (BDD) | İşlevsel uygunluk | Cucumber (Gün 6+) |

### 5.2 Test Tasarım Teknikleri (29119-4)
| Teknik | Nerede |
|---|---|
| Denklik sınıfı (equivalence partitioning) | Login: geçerli / geçersiz kullanıcı / geçersiz parola / boş alan |
| Sınır değer analizi | Checkout: posta kodu boş / 1 karakter / çok uzun |
| Karar tablosu | Checkout form alanları (ad, soyad, posta kodu) dolu/boş kombinasyonları |
| Durum geçişi | Sepet: boş → ürün var → checkout → tamamlandı |
| Tecrübeye dayalı (error guessing) | Özel kullanıcılar (`problem_user`, `error_user`) |

### 5.2a Otomasyon Yaklaşımı
- Test piramidine göre: API testleri (REST Assured) UI testlerinden fazla olmalıdır; UI testleri yalnızca kritik kullanıcı akışları için yazılır.
- Otomasyona aday: tekrar eden, yüksek riskli, regresyonda her seferinde koşan testler. Manuel kalır: tek seferlik, görsel/kullanılabilirlik ağırlıklı, keşif (exploratory) testleri.
- Mimari: Page Object Model, ThreadLocal DriverManager ile paralel koşum, explicit wait, hata anında ekran görüntüsü.

### 5.3 Test Verisi
- SauceDemo'nun herkese açık kullanıcıları: `standard_user`, `locked_out_user`, `problem_user`, `performance_glitch_user`, `error_user`, `visual_user` (parola: `secret_sauce`).
- Veri odaklı testlerde TestNG `@DataProvider` kullanılır.

### 5.4 Test Ortamı
| Bileşen | Değer |
|---|---|
| İşletim sistemi | Windows 11 (lokal), Ubuntu (CI, Gün 11) |
| Java / Build | Java 25, Maven Wrapper |
| Tarayıcı | Chrome (varsayılan), Firefox |
| Konfigürasyon | `src/test/resources/config.properties` |

### 5.5 Tekrar Test ve Regresyon
- Düzeltilen her hata için **tekrar test (re-test)**: hatayı bulan test, düzeltme sonrası tekrar koşulur.
- Her push'ta smoke, her gün (ileride CI zamanlayıcı ile) tam regresyon.

### 5.6 Askıya Alma ve Devam Etme Kriterleri
**Askıya alma:**
- Smoke testlerinden biri fail olursa test koşumu askıya alınır (build test edilebilir değil).
- SUT (SauceDemo) erişilemezse koşum askıya alınır.

**Devam etme:**
- Smoke hatası düzeltilip yeni sürüm geldiğinde önce hatayı bulan test **tekrar test (re-test)** ile koşulur, ardından smoke seti %100 geçerse teste kalınan yerden devam edilir.
- SUT tekrar erişilebilir olduğunda smoke seti koşulur ve geçerse teste devam edilir.

### 5.7 Giriş ve Çıkış (Tamamlanma) Kriterleri
**Giriş:** Test ortamı erişilebilir, smoke seti %100 geçti.
**Çıkış:**
- Kapsamdaki gereksinimlerin %100'ü en az 1 test ile karşılanmış (RTM'de boş satır yok).
- Yüksek riskli (skor ≥ 6) gereksinimlerin testlerinin %100'ü geçti.
- Açık kritik/yüksek önemde hata yok.
- Tüm testlerin geçme oranı ≥ %95; kalanlar bilinen hata olarak raporlandı.

### 5.8 Metrikler
| Metrik | Formül |
|---|---|
| Gereksinim kapsama oranı | Testi olan gereksinim / toplam gereksinim |
| Test geçme oranı | Geçen / koşulan |
| Hata yoğunluğu | Hata sayısı / özellik |
| Hata kaçağı (defect leakage) | Testten sonra bulunan hata / toplam hata |

### 5.9 Test Çıktıları (Deliverables)
Test Planı (bu doküman), RTM, otomasyon kodu, test koşum raporları, hata kayıtları, Test Özet (Tamamlanma) Raporu.

---

## 6. Test Faaliyetleri ve Tahminler
| Faaliyet | Tahmini süre |
|---|---|
| Gereksinim analizi + RTM | 0,5 gün |
| Test tasarımı | 1 gün |
| Otomasyon geliştirme (login, envanter, sepet, checkout) | 3 gün |
| Koşum + hata raporlama | 1 gün |
| Test özet raporu | 0,5 gün |

## 7. Personel ve Eğitim
| Rol | Kişi | Eğitim ihtiyacı |
|---|---|---|
| Test mühendisi | Seda K. | Cucumber, REST Assured (plan dahilinde) |

## 8. Takvim
14 günlük plan tablosuna göre ilerler (Gün 3: plan + RTM, Gün 11: CI, Gün 14: test özet raporu).
