# language: tr
# Sayfa: /dropdown (DropdownPage)
# Adım tanımları: AcilirMenuAdimlari.java

Özellik: Açılır menüden seçim
  Kullanıcı açılır menüden bir seçenek seçebilmeli ve seçimi ekranda görmeli.

  Geçmiş:
    Diyelim ki açılır menü sayfasındayım

  # Başlangıç durumu: henüz seçim yapılmamış
  Senaryo: Sayfa açıldığında seçim yapılmamış olmalı
    O zaman seçili seçenek "Please select an option" olmalı
    Ve menüde 3 seçenek bulunmalı

  # Pozitif, veri güdümlü
  Senaryo taslağı: Menüden seçenek seçilir
    Eğer ki menüden "<secenek>" seçeneğini seçersem
    O zaman seçili seçenek "<secenek>" olmalı

    Örnekler:
      | secenek  |
      | Option 1 |
      | Option 2 |

  # Seçimi değiştirmek: son seçim geçerli olmalı
  Senaryo: Seçim değiştirilebilir
    Eğer ki menüden "Option 1" seçeneğini seçersem
    Ve menüden "Option 2" seçeneğini seçersem
    O zaman seçili seçenek "Option 2" olmalı
