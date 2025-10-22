@mertcan3
Feature: Urun siparisleri ve hediye bilgileri

  Scenario: Her siparise ait hediye bilgilerini listeleme
    When Siparişlere ait hediye bilgileri çekilir
    Then Sipariş ve hediye bilgileri ekranda gösterilir