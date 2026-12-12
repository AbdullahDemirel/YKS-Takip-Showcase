<p align="center">
  <img src="assets/readme-banner.png" alt="YKS Takip — Kotlin, Android ve Firebase">
</p>

[Google Play](https://play.google.com/store/apps/details?id=com.abdullahdemirel.ykstakip)

![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-Native-3DDC84?logo=android&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-Authentication%20%26%20Database-FFCA28?logo=firebase&logoColor=black)

# YKS Takip

YKS Takip, üniversite sınavına hazırlanan öğrencilerin çalışma süreçlerini tek yerden yönetebilmesi için Kotlin ile geliştirdiğim native Android uygulamasıdır. Uygulama; TYT ve AYT konu takibini, çalışma süresini, günlük hedefleri, deneme sonuçlarını ve sınava hazırlık araçlarını bir araya getirir.

## Ekran görüntüleri

<p align="center">
  <img src="screenshots/01-dashboard-dark.png" width="190" alt="YKS Takip ana ekranı">
  <img src="screenshots/02-tools-dark.png" width="190" alt="Çalışma araçları">
  <img src="screenshots/03-tyt-progress-dark.png" width="190" alt="TYT ders ilerlemeleri">
  <img src="screenshots/04-flashcards-dark.png" width="190" alt="Günlük bilgi kartları">
</p>

<p align="center">
  <img src="screenshots/05-exam-selection-dark.png" width="190" alt="Deneme türü seçimi">
</p>

## Öne çıkan özellikler

- TYT ve AYT için konu bazlı ilerleme takibi
- Çalışma kronometresi ve çalışma kayıtları
- Günlük hedef ve yapılacaklar yönetimi
- Deneme sonucu kaydı ve takibi
- YKS net hesaplama aracı
- Yıllara göre soru dağılımı inceleme
- Günlük bilgi kartları
- Gerçek sınav süresine uygun sınav simülasyonu
- Açık ve koyu tema desteği

## Teknik yapı

- **Kotlin** ile native Android geliştirme
- **XML Layouts** ve Material Components tabanlı arayüz
- **RecyclerView** ile dinamik liste ve durum yönetimi
- **Firebase Authentication** ile kullanıcı oturumu
- **Firebase Realtime Database** ile bulut veri işlemleri
- **SharedPreferences** ile cihaz üzerinde yerel veri saklama
- Activity yaşam döngüsüne uygun listener ve sayaç temizliği
- Gradle Kotlin DSL tabanlı proje yapılandırması

```mermaid
flowchart LR
    UI[Activity ve XML arayüzleri] --> LIST[RecyclerView Adapter'ları]
    UI --> LOGIC[İlerleme, sayaç ve hedef yönetimi]
    UI --> AUTH[Firebase Authentication]
    LOGIC --> DATA[Firebase Realtime Database]
    UI --> LOCAL[SharedPreferences]
```

## Bu depo ne içeriyor?

Ana uygulamanın kaynak kodu private tutulmaktadır. Bu public depo, geliştirme yaklaşımımı ve Android/Kotlin kod düzenimi göstermek amacıyla hazırlanmıştır.

`code-samples/` klasöründe gerçek uygulamadan alınmış, güvenli ve sınırlandırılmış kod kesitleri bulunur:

- [`SubjectAdapterExcerpt.kt`](code-samples/SubjectAdapterExcerpt.kt) — RecyclerView satır durumu ve listener yönetimi
- [`SubjectProgressExcerpt.kt`](code-samples/SubjectProgressExcerpt.kt) — konu durumlarının işlenmesi ve ilerleme yüzdesi
- [`ChronometerFormattingExcerpt.kt`](code-samples/ChronometerFormattingExcerpt.kt) — çalışma süresinin biçimlendirilmesi
- [`ExamTimerStateExcerpt.kt`](code-samples/ExamTimerStateExcerpt.kt) — sınav sayacı ve Activity yaşam döngüsü
- [`LocalizedDateExcerpt.kt`](code-samples/LocalizedDateExcerpt.kt) — Türkçe tarih gösterimi ve tarih anahtarı
- [`RealtimeListenerLifecycleExcerpt.kt`](code-samples/RealtimeListenerLifecycleExcerpt.kt) — gerçek zamanlı veri işleme ve listener temizliği

Bu örnekler tek başına çalıştırılabilir bir uygulama oluşturmaz. Firebase bağlantı yolları, API anahtarları, imzalama dosyaları, kullanıcı verileri, mağaza yapılandırmaları ve uygulamanın ticari kaynak kodu paylaşılmamıştır.

## Geliştirici

**Abdullah Demirel**

Kotlin / Native Android Mobil Uygulama Geliştirme

- [GitHub profili](https://github.com/AbdullahDemirel)
- [Google Play uygulaması](https://play.google.com/store/apps/details?id=com.abdullahdemirel.ykstakip)
