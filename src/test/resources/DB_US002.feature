@mertcan2
Feature: Toplanti durum ozetleri

  Scenario: Aktif, Acık ve Tamamlanmis toplantilarin toplam sayisini ve oranini hesaplama
    When Toplantı durum özetleri hesaplanır
    Then Toplam sayılar ve oranlar ekranda gösterilir