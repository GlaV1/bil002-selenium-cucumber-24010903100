# language: tr
# Sayfalar: /login (LoginPage), /secure (SecureAreaPage)
# Adım tanımları: GirisAdimlari.java
# Demo hesabı sitenin kendi giriş sayfasında yazılıdır: tomsmith / SuperSecretPassword!

Özellik: Giriş ve güvenli alan
  Kayıtlı kullanıcı, doğru bilgilerle güvenli alana girebilmeli;
  yanlış bilgilerde neyin yanlış olduğunu söyleyen bir hata görmeli.

  Geçmiş:
    Diyelim ki giriş sayfasındayım

  # Pozitif: ana akış
  Senaryo: Geçerli kullanıcı giriş yapar
    Eğer ki "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparsam
    O zaman güvenli alan sayfasını görmeliyim
    Ve "You logged into a secure area!" bildirimini görmeliyim

  # Negatif, veri güdümlü: her satır ayrı bir senaryo olarak çalışır
  Senaryo taslağı: Geçersiz bilgilerle giriş reddedilir
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    O zaman giriş sayfasında olmalıyım
    Ve "<mesaj>" bildirimini görmeliyim

    Örnekler:
      | kullanici | sifre                | mesaj                     | aciklama                         |
      | ali_veli  | SuperSecretPassword! | Your username is invalid! | kayıtlı olmayan kullanıcı        |
      | tomsmith  | yanlis_sifre         | Your password is invalid! | doğru kullanıcı, yanlış şifre    |
      | TOMSMITH  | SuperSecretPassword! | Your username is invalid! | büyük harf: ad büyük/küçük duyarlı |
      | tomsmith  |                      | Your password is invalid! | şifre alanı boş                  |
      |           |                      | Your username is invalid! | iki alan da boş                  |

  # Pozitif: oturumu kapatma
  Senaryo: Giriş yapan kullanıcı çıkış yapar
    Eğer ki "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparsam
    Ve çıkış yaparsam
    O zaman giriş sayfasında olmalıyım
    Ve "You logged out of the secure area!" bildirimini görmeliyim

  # Negatif: yetkisiz erişim
  Senaryo: Giriş yapmadan güvenli alana girilemez
    Eğer ki güvenli alan adresine doğrudan gidersem
    O zaman giriş sayfasında olmalıyım
    Ve "You must login to view the secure area!" bildirimini görmeliyim
