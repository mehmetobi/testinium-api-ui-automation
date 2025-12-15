Feature: Beymen alışveriş senaryosu

  Scenario: Excel'den arama terimleriyle ürün ekleme ve sepet doğrulama
    Given Beymen ana sayfası açılır
    And çerez bildirimi varsa kabul edilir
    And cinsiyet "Erkek" seçilir
    When Excel'den "Sheet1" sayfasındaki 1. satır 1. sütundan arama terimi yazılır
    And arama kutusu temizlenir
    And Excel'den "Sheet1" sayfasındaki 2. satır 1. sütundan arama terimi yazılır ve Enter'a basılır
    Then sonuç sayfası yüklenir ve ürünler görünür
    When sonuçlardan rastgele bir ürün seçilir
    Then ürün sayfası yüklenir
    And ürün adı ve fiyatı txt dosyasına yazılır
    When ürün sepete eklenir
    Then sepetteki birim fiyat ile ürün sayfasındaki fiyat eşittir
    When sepet adedi 2 yapılır
    Then satır toplamı birim fiyatın 2 katına eşittir
    When sepetteki ürün silinir
    Then sepetin boş olduğu doğrulanır