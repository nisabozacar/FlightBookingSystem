# Flight Booking System (Java) ✈️

Bu proje, 2025 yılında **Nesne Yönelimli Programlama (OOP)** prensiplerini derinlemesine anlamak ve karmaşık bir sistemi modellemek amacıyla geliştirilmiş bir eğitim çalışmasıdır.

## 🚀 Proje Hakkında
Proje; uçuş yönetimi, koltuk rezervasyonu, mevsimsel fiyatlandırma stratejileri ve ödeme süreçlerini içeren bir uçuş simülasyonudur. Sistemde soyut sınıflar, arayüzler ve kalıtım yapıları kullanılarak esnek bir mimari hedeflenmiştir.

## ⚠️ Önemli Not (Gelişim Süreci)
Bu depo, yazılım yolculuğumdaki gelişim sürecini takip etmek amacıyla oluşturulmuş bir arşivdir. Kodun bazı bölümlerinde, o dönemki öğrenme sürecimin bir parçası olan ve teknik analizi aşağıda paylaşılan bilinen hatalar bulunmaktadır:

### Bilinen Hatalar ve Teknik Analizler:
* **Fiyat Hesaplama Hatası:** `AbstractPricingStrategy` sınıfındaki mantık hatası nedeniyle (vergi ve indirimlerin toplam fiyatla tekrar çarpılması), sistem bilet fiyatlarını beklenenden yüksek hesaplamaktadır.
* **Zaman ve İptal Mantığı:** İptal ücreti hesaplamalarında milisaniye/saat dönüşüm hatasından kaynaklı (`7200 saat` gibi) gerçekçi olmayan zaman limitleri mevcuttur.
* **Karakter Kodlaması:** `BookingStatus` enum yapısında Java standartlarına uygun olmayan Türkçe karakter (`İ`) kullanımı mevcuttur.
* **Legacy API Kullanımı:** Tarih ve zaman işlemleri için modern `java.time` kütüphanesi yerine eski `java.util.Calendar` sınıfı kullanılmıştır.

## 🛠 Kullanılan Teknolojiler ve Konseptler
* **Dil:** Java
* **OOP Prensipleri:** Kalıtım (Inheritance), Çok Biçimlilik (Polymorphism), Soyutlama (Abstraction), Kapsülleme (Encapsulation).
* **Veri Yapıları:** Dinamik dizi yönetimi için `ArrayList` ve nesne dizileri.

---

### 💻 Nasıl Çalıştırılır?
1. Bu depoyu klonlayın: `git clone https://github.com/kullanici-adin/FlightBookingSystem.git`
2. `flightmain.java` dosyasını favori IDE'nizle (IntelliJ, Eclipse veya VS Code) açın.
3. `main` metodunu çalıştırarak konsol üzerinden uçuş senaryolarını test edin.

---
*Bu proje geliştirilmeye devam edilmemektedir, ancak kod yapısı incelenebilir.*
