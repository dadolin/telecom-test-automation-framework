@login
Feature: Kullanıcı girişi
  Kayıtlı kullanıcı olarak SauceDemo'ya giriş yapmak istiyorum böylece ürünleri görebileyim

  Background:
    Given kullanıcı giriş sayfasındadır

  @smoke @REQ-LOG-01
  Scenario: Geçerli kullanıcı sisteme girer
    When "standard_user" ve "secret_sauce" ile giriş yapar
    Then ürünler sayfasını görür

  @regression
  Scenario Outline: Geçersiz girişte hata mesajı gösterilir
    When "<kullanici>" ve "<parola>" ile giriş yapar
    Then "<mesaj>" hata mesajını görür

    @REQ-LOG-02
    Examples: Hatalı kullanıcı veya parola
      | kullanici     | parola       | mesaj                                                                     |
      | useruser      | secret_sauce | Epic sadface: Username and password do not match any user in this service |
      | standard_user | user123      | Epic sadface: Username and password do not match any user in this service |
      | Standard_User | secret_sauce | Epic sadface: Username and password do not match any user in this service |
    @REQ-LOG-03
    Examples: Kilitli kullanıcı
      | kullanici       | parola       | mesaj                                               |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out. |

    @REQ-LOG-04
    Examples: Boş alanlar
      | kullanici     | parola       | mesaj                              |
      |               | secret_sauce | Epic sadface: Username is required |
      | standard_user |              | Epic sadface: Password is required |



