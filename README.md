# YKS Takip

<p align="center">
  <img src="assets/app-icon.png" width="128" alt="YKS Takip uygulama logosu">
</p>

<p align="center">
  <strong>YKS hazırlık sürecini tek ekranda planlamak ve takip etmek için geliştirilmiş native Android uygulaması.</strong>
</p>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=com.abdullahdemirel.ykstakip"><strong>Google Play Store'da görüntüle</strong></a>
</p>

> Bu depo, yayımlanmış uygulamanın sınırlı bir teknik tanıtımıdır. Uygulamanın tam kaynak kodu güvenlik ve fikrî mülkiyet nedenleriyle özel depoda tutulmaktadır.

## Proje tanıtımı

YKS Takip; TYT ve AYT hazırlığı yapan öğrencilerin konu ilerlemelerini, çalışma sürelerini, günlük hedeflerini ve deneme sonuçlarını takip edebilmesi amacıyla geliştirilmiştir. Uygulama, farklı takip araçlarını tek bir mobil deneyimde bir araya getirir ve açık/koyu tema desteği sunar.

## Temel özellikler

- TYT ve AYT dersleri için konu bazlı ilerleme takibi
- Çalışma kronometresi ve çalışma kayıtları
- Günlük hedef ve yapılacaklar yönetimi
- Deneme sonucu kaydı ve takibi
- YKS net hesaplama aracı
- Yıllara göre soru dağılımı inceleme
- Günlük bilgi kartları
- Gerçek sınav süresine uygun sınav simülasyonu
- Açık ve koyu tema desteği

## Kullanılan teknolojiler

| Alan | Teknoloji |
|---|---|
| Programlama dili | Kotlin |
| Platform | Native Android |
| Arayüz | XML Layouts, Material Components, RecyclerView |
| Kimlik doğrulama | Firebase Authentication |
| Veri yönetimi | Firebase Realtime Database, SharedPreferences |
| Derleme sistemi | Gradle Kotlin DSL |
| Minimum Android sürümü | Android 7.0 (API 24) |

## Uygulama mimarisi

Proje, Android `Activity` sınıfları üzerinden ekran ve yaşam döngüsü yönetimi; `RecyclerView.Adapter` sınıfları üzerinden liste sunumu; Firebase servisleri üzerinden kullanıcı oturumu ve bulut veri işlemleri gerçekleştiren sade bir katmanlı yapıya sahiptir.

```mermaid
flowchart LR
    UI[Activity ve XML arayüzleri] --> LIST[RecyclerView Adapter'ları]
    UI --> LOGIC[İlerleme, sayaç ve hedef mantığı]
    UI --> AUTH[Firebase Authentication]
    LOGIC --> DATA[Firebase Realtime Database]
    UI --> LOCAL[SharedPreferences]
```

## Teknik geliştirme detayları

- RecyclerView içindeki tekrar kullanılan görünümlerde listener durumları kontrollü biçimde yönetilir.
- Kronometre değeri saat, dakika ve saniye formatına dönüştürülerek arayüze aktarılır.
- Tarih gösteriminde Türkçe yerelleştirme ve veri anahtarı için ayrı formatlar kullanılır.
- Firebase dinleyicileri ekran yaşam döngüsünde kaldırılarak gereksiz dinleme önlenir.
- Kullanıcıya ait kayıtlar kimliği doğrulanmış oturum üzerinden yönetilir.

## Seçilmiş kaynak kod örnekleri

Showcase kapsamında yalnızca genel Android geliştirme yaklaşımını gösteren, güvenli ve kısa kesitler paylaşılmıştır. Bu dosyalar tek başına çalıştırılabilir bir uygulama oluşturmaz.

### RecyclerView durum yönetimi

[`SubjectAdapterExcerpt.kt`](code-samples/SubjectAdapterExcerpt.kt), geri dönüştürülen satırlarda `CheckBox` listener'ının önce temizlenip ardından güncel durumla tekrar bağlanmasını gösterir.

### Kronometre biçimlendirme

[`ChronometerFormattingExcerpt.kt`](code-samples/ChronometerFormattingExcerpt.kt), saniye cinsinden tutulan çalışma süresinin kullanıcıya okunabilir biçimde sunulmasını gösterir.

### Yerelleştirilmiş tarih gösterimi

[`LocalizedDateExcerpt.kt`](code-samples/LocalizedDateExcerpt.kt), kullanıcıya gösterilen Türkçe tarih ile uygulama içi tarih anahtarının farklı formatlarda hazırlanmasını gösterir.

### Konu ilerleme durumunun işlenmesi

[`SubjectProgressExcerpt.kt`](code-samples/SubjectProgressExcerpt.kt), buluttan okunan konu durumlarının yerel listeyle eşleştirilmesini, tamamlanan konuların sayılmasını ve yüzde değerinin arayüze aktarılmasını gösterir. Veritabanı bağlantı yolu bu kesite dahil edilmemiştir.

### Sınav süresi ve sayaç durum yönetimi

[`ExamTimerStateExcerpt.kt`](code-samples/ExamTimerStateExcerpt.kt), `CountDownTimer` ile kalan sürenin ve simüle edilen sınav saatinin güncellenmesini; Activity sonlandırıldığında sayacın temizlenmesini gösterir.

### Gerçek zamanlı veri ve yaşam döngüsü

[`RealtimeListenerLifecycleExcerpt.kt`](code-samples/RealtimeListenerLifecycleExcerpt.kt), Firebase sonucunun modele dönüştürülmesini, RecyclerView listesinin yenilenmesini ve Activity kapanırken aktif dinleyicinin kaldırılmasını gösterir. Firebase referansının oluşturulduğu özel bölüm paylaşılmamıştır.

## Uygulama ekranları

<p align="center">
  <img src="screenshots/01-dashboard-dark.png" width="24%" alt="YKS Takip ana ekranı">
  <img src="screenshots/02-tools-dark.png" width="24%" alt="YKS Takip çalışma araçları">
  <img src="screenshots/03-tyt-progress-dark.png" width="24%" alt="TYT ders ilerlemeleri">
  <img src="screenshots/04-flashcards-dark.png" width="24%" alt="Günlük bilgi kartları">
</p>

<p align="center">
  <img src="screenshots/05-exam-selection-dark.png" width="24%" alt="Deneme türü seçimi">
</p>

## Google Play Store

Uygulama Android kullanıcıları için Google Play Store'da yayımlanmıştır:

**[YKS Takip'i Google Play Store'da aç](https://play.google.com/store/apps/details?id=com.abdullahdemirel.ykstakip)**

## Showcase kapsamı

Bu public depo aşağıdakileri içermez:

- Uygulamanın eksiksiz kaynak kodu
- API anahtarları, erişim tokenları veya Firebase yapılandırması
- Keystore ve imzalama bilgileri
- Kullanıcı verileri
- Özel veritabanı kuralları ve servis yapılandırmaları
- Üretim ortamına ait gizli bilgiler

Paylaşılan kod kesitleri, gerçek projeden alınmış ve yalnızca geliştirilen Android/Kotlin yaklaşımını gösterecek şekilde sınırlandırılmıştır.

## Geliştirici

**Abdullah Demirel**

- GitHub: [github.com/AbdullahDemirel](https://github.com/AbdullahDemirel)
- Uygulama: [Google Play Store](https://play.google.com/store/apps/details?id=com.abdullahdemirel.ykstakip)
