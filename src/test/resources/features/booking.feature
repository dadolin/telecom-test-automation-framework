@api
  Feature: Rezervasyon servisi
    Rezervasyon sistemini kullanan bir uygulama olarak kayıt oluşturmak istiyorum

  @smoke
  Scenario: Oluşturulan rezervasyon aynı fiyatla kaydedilir
    Given "Ayse" "Test" adına 250 fiyatlı rezervasyon hazırlanır
    When rezervasyon servise gönderilir
    Then servis 200 durum kodu döner
    And kaydedilen rezervasyonun fiyatı 250 olur
