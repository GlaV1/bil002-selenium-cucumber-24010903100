# language: tr
# Sayfa: /dynamic_loading/1 ve /2 (DynamicLoadingPage)
# Adım tanımları: DinamikYuklemeAdimlari.java
# Amaç: içeriği geç gelen bir sayfada açık bekleme (WebDriverWait) ile kararlı test yazmak.

Özellik: Dinamik olarak yüklenen içerik
  Kullanıcı "Start" düğmesine bastığında, kısa bir yüklemeden sonra
  sonuç mesajını görebilmeli.

  # Pozitif, veri güdümlü: aynı akış iki farklı teknik yapıda da çalışmalı
  Senaryo taslağı: Başlat düğmesine basınca sonuç yüklenir
    Diyelim ki dinamik yükleme sayfasının <ornek>. örneğini açtım
    Eğer ki başlat düğmesine basarsam
    O zaman yükleme bittiğinde "Hello World!" metnini görmeliyim

    Örnekler:
      | ornek | aciklama                                    |
      | 1     | metin baştan sayfada var ama gizli          |
      | 2     | metin yükleme bitince sayfaya sonradan ekleniyor |

  # Negatif: başlatılmadan sonuç gösterilmemeli
  Senaryo: Başlatılmadan önce gizli metin görünmez
    Diyelim ki dinamik yükleme sayfasının 1. örneğini açtım
    O zaman sonuç metni henüz görünmemeli
    Ve sonuç metni sayfada gizli olarak bulunmalı

  Senaryo: Başlatılmadan önce sonradan eklenen metin sayfada hiç yoktur
    Diyelim ki dinamik yükleme sayfasının 2. örneğini açtım
    O zaman sonuç metni henüz görünmemeli
    Ve sonuç metni sayfada hiç bulunmamalı
