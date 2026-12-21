@login
Feature: Kullanıcı girişi
  Kayıtlı kullanıcı olarak SauceDemo'ya giriş yapmak istiyorum böylece ürünleri görebileyim

  Background:
    Given kullanıcı giriş sayfasındadır

  @smoke @REQ-LOG-01
  Scenario: Geçerli kullanıcı sisteme girer
    When "standard_user" ve "secret_sauce" ile giriş yapar
    Then ürünler sayfasını görür

  @regression @REQ-LOG-03
  Scenario: Kilitli kullanıcı sisteme giremez
    When "locked_out_user" ve "secret_sauce" ile giriş yapar
    Then "Epic sadface: Sorry, this user has been locked out." hata mesajını görür

  @regression @REQ-LOG-04
  Scenario: Kullanıcı adı boşken sisteme girilemez
    When "" ve "secret_sauce" ile giriş yapar
    Then "Epic sadface: Username is required" hata mesajını görür

  @regression @REQ-LOG-04
  Scenario: Parola boşken sisteme girilemez
    When "standard_user" ve "" ile giriş yapar
    Then "Epic sadface: Password is required" hata mesajını görür

