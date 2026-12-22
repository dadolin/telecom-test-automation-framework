@inventory
  Feature: Ürün listesi
    Giriş yapmış kullanıcı olarak ürünleri listelemek istiyorum böylece istediğim ürünü seçebileyim

  Background:
    Given kullanıcı giriş sayfasındadır
    And "standard_user" ve "secret_sauce" ile giriş yapar

    @regression @REQ-INV-02
      Scenario: Sıralama seçenekleri listelenir
      Then sıralama seçenekleri şunlardır:
        | Name (A to Z)       |
        | Name (Z to A)       |
        | Price (low to high) |
        | Price (high to low) |


    @regression @REQ-INV-01
    Scenario: Ürünler doğru fiyatla listelenir
      Then ürün fiyatları şöyledir:
        | ürün                    | fiyat  |
        | Sauce Labs Backpack     | $29.99 |
        | Sauce Labs Bike Light   | $9.99  |
        | Sauce Labs Bolt T-Shirt | $15.99 |