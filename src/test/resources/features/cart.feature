@cart
Feature: Sepet
  Giriş yapmış kullanıcı olarak ürünleri sepete eklemek istiyorum böylece birlikte satın alabileyim

  Background:
    Given kullanıcı giriş sayfasındadır
    And "standard_user" ve "secret_sauce" ile giriş yapar

  @regression @REQ-CART-01
  Scenario: Eklenen ürünler sepette aynı fiyatla görünür
    When "Sauce Labs Backpack" ürününü sepete ekler
    And "Sauce Labs Bike Light" ürününü sepete ekler
    And sepeti açar
    Then sepette eklediği ürünleri aynı fiyatla görür