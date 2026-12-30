# BUG-001: 1002 numaralı faturanın ara toplamı kalemlerinin toplamından 25 TL düşük

> Yapı: ISO/IEC/IEEE 29119-3 olay raporu (incident report).
> **Not:** Veriler hayalidir. Bu hata, testin gerçekten hata yakaladığını göstermek için test verisine bilerek konmuştur.

| Alan | Değer |
|---|---|
| Hata No | BUG-001 |
| Durum | Açık |
| Önem (severity) | Yüksek: müşteriye yanlış tutar yansıyor |
| Öncelik (priority) | Yüksek: fatura gönderilmeden düzeltilmeli |
| Bulan | Seda K. |
| Bulunma tarihi | 28.12.2026 |
| Gereksinim | REQ-DB-01: Faturanın ara toplamı, fatura kalemlerinin toplamına eşittir. |
| Test | TC-019, `InvoiceDbTest#subtotalMatchesItemsTotal` |
| Ortam | H2 2.6.260 (bellekte, Oracle uyumluluk modu), Java 25, Windows 11 |
| Test verisi | `src/test/resources/db/schema.sql`, `src/test/resources/db/data.sql` |

## Özet
1002 numaralı faturada ara toplam 450,00 TL yazıyor. Faturanın iki kaleminin toplamı ise 475,00 TL.

## Tekrarlama Adımları
1. Projenin ana klasöründe terminal aç.
2. Şu komutu çalıştır:
   ```powershell
   .\mvnw.cmd test "-Dtest=InvoiceDbTest"
   ```
3. `subtotalMatchesItemsTotal` testinin sonucuna bak.

Tekrarlanma: her koşuda.

## Beklenen Sonuç
Ara toplamı kalem toplamından farklı fatura bulunmaz, test geçer.

## Gerçekleşen Sonuç
Test kalır ve şu mesajı verir:

```text
Kalem toplamı tutmayan faturalar: [1002] expected [true] but found [false]
```

## Kanıt

`invoice_items` tablosunda 1002'nin kalemleri:

| Kalem | Tutar |
|---|---|
| Aylık tarife | 400,00 |
| Yurt dışı kullanım | 75,00 |
| **Toplam** | **475,00** |

`invoices` tablosundaki değerler ve kalemlere göre olması gerekenler:

| Alan | Kayıtlı | Kalemlere göre | Fark |
|---|---|---|---|
| Ara toplam | 450,00 | 475,00 | 25,00 |
| Vergi (%20) | 90,00 | 95,00 | 5,00 |
| Genel toplam | 540,00 | 570,00 | 30,00 |

Hatayı bulan sorgu:

```sql
SELECT i.invoice_id
FROM invoices i
JOIN invoice_items it ON i.invoice_id = it.invoice_id
GROUP BY i.invoice_id, i.subtotal
HAVING i.subtotal <> SUM(it.amount);
```

## Etki
- Kalemler doğruysa müşteriye 30,00 TL eksik fatura kesilmiştir.
- Kontrol edilen 3 faturadan 1'i etkileniyor.
- Vergi testi (TC-020) bu faturada geçer, çünkü vergi yanlış ara toplam üzerinden tutarlı hesaplanmıştır. Hatayı yalnızca kalem toplamı testi yakalar.

## Neden
Henüz bilinmiyor. İki olasılık araştırılmalı: ara toplam eksik hesaplanmış olabilir ya da kalemlerden birinin tutarı yanlış kaydedilmiş olabilir.

## Kapatma Kriteri
1. Düzeltmeden sonra TC-019 tekrar koşulur ve geçer (tekrar test).
2. Diğer fatura testleri de geçer (regresyon).
3. Testten `known-bug` grubu kaldırılır, test ana koşuya alınır.
4. RTM'de TC-019 "Geçti" olarak güncellenir.
