# Test Özet Raporu

> Yapı: ISO/IEC/IEEE 29119-3 test tamamlanma raporu (test completion report).

| Alan | Değer |
|---|---|
| Doküman No | TSR-001 |
| Tarih | 30.12.2026 |
| Hazırlayan | Seda K. |
| Bağlı dokümanlar | [Test planı](test-plan.md), [RTM](rtm.xlsx), [BUG-001](bug-report-BUG-001.md) |
| Ortam | Windows 11, Java 25, Chrome (headless), Restful-Booker (lokal), H2 (bellekte) |

## 1. Sonuç
**Test planındaki çıkış kriterleri karşılanmadı, test süreci tamamlanmış sayılmaz.**
Yazılan testler bir tanesi dışında geçti. Ancak ödeme akışının testi yok ve yüksek önemde bir hata açık.

## 2. Sayılar

| Ölçü | Sonuç |
|---|---|
| Ana koşu (`mvnw clean test`) | 26 test, 26 geçti |
| RTM'de koşulan test senaryosu | 19: 18 geçti, 1 kaldı (%94,7) |
| Testi tasarlanmış gereksinim | 15 / 19 (%78,9), biri henüz yazılmadı (REQ-CHK-02) |
| Testi geçen gereksinim | 13 / 19 (%68,4) |
| Açık hata | 1 (BUG-001, yüksek önem) |

Ana koşu ile RTM sayıları farklıdır. RTM'de veri setleri tek senaryo sayılır, ana koşuda her veri satırı ayrı testtir.
BUG-001'i gösteren test `known-bug` grubunda olduğu için ana koşuya girmez, ayrıca koşulur.

## 3. Çıkış Kriterleri

| Kriter (test planı 5.7) | Gerçekleşen | Durum |
|---|---|---|
| Her gereksinimin en az 1 testi var | 15 / 19 tasarlandı, 14 / 19 koşuldu | Karşılanmadı |
| Yüksek riskli gereksinimlerin testleri geçti | Ödeme testleri yok, sepet testi kısmi | Karşılanmadı |
| Açık kritik veya yüksek önemde hata yok | BUG-001 açık | Karşılanmadı |
| Geçme oranı en az %95 | %94,7 | Karşılanmadı |

## 4. Hatalar

| No | Özet | Önem | Durum |
|---|---|---|---|
| BUG-001 | Fatura 1002'nin ara toplamı, kalem toplamından 25 TL düşük | Yüksek | Açık |

BUG-001, test verisine bilerek konmuş örnek bir hatadır.

## 5. Performans (Restful-Booker, `GET /booking`, lokal)

| Test | Yük | p95 | Hata |
|---|---|---|---|
| Load | 10 kullanıcı | 6 ms | %0 |
| Stress | 400 kullanıcı | 26 ms | %0 |
| Stress | 800 kullanıcı | 167 ms | %0 |
| Spike, normal kullanıcılar | 50 kullanıcı, 800 kişilik ani dalga anında | 165 ms | %0 |

- Doygunluk 400 ile 800 kullanıcı arasında başladı. 800 kullanıcıya kadar hata görülmedi.
- Spike dalgasındaki 16.000 isteğin 103'ü (%0,64) hata aldı. Normal kullanıcılar sonraki 5 saniyelik dilimde eski hızına döndü.
- JMeter ve API aynı bilgisayarda çalıştı. Bu sayılar canlı ortam kapasitesi değildir.

## 6. Kalan Riskler

| Risk | Nedeni |
|---|---|
| Ödeme tutarı yanlış hesaplanabilir | REQ-CHK-01, 02 ve 03 test edilmedi |
| Sepet sayısı yanlış görünebilir, ürün çıkarma çalışmayabilir | Sepet ikonundaki sayı ve REQ-CART-02 test edilmedi |
| Çıkış yapılamayabilir | REQ-LOG-05 test edilmedi |
| Ürünler fiyata göre yanlış sıralanabilir | Test yalnızca seçilen seçeneği doğruluyor |
| Token'sız kayıt silinebilir | Token'sız güncelleme test edildi, silme edilmedi |

## 7. Öneriler
1. Önce ödeme testleri yazılmalı. Riski en yüksek alan budur.
2. BUG-001 düzeltilip TC-019 tekrar koşulmalı.
3. Sepet ve sıralama testleri tamamlanmalı, ardından bu rapor güncellenmeli.
