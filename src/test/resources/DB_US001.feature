@mertcan1
Feature: Kullanici toplanti surelerini hesaplama

  Scenario: Email'e gore toplam toplanti suresini dakika cinsinden hesaplama
    Given Kullanıcının email'i "oske.work@gmail.com"
    When Kullanıcının toplantı süreleri toplanır
    Then Toplam toplantı süresi dakika cinsinden ekranda gösterilir