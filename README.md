<p align="right">Türkçe · <a href="README.en.md">English</a></p>

![KararVer — Kaynakları birleştir. Seçenekleri karşılaştır.](assets/banner.svg)

# KararVer

Ürün bağlantıları, PDF ve görsellerdeki bilgileri tek tabloda bir araya getiren karar destek web uygulaması. Aynı kategorideki 2–3 seçenek, kullanıcının seçtiği özellikler ve verdiği puanlarla karşılaştırılır.

![Java 21 · Spring Boot 3.5 · TypeScript · Next.js 16 · PostgreSQL · Docker](assets/stack.svg)

**[Uygulamayı kullan → kararver-chi.vercel.app](https://kararver-chi.vercel.app/)** · [Kod örnekleri](code-samples/README.md)

Bu depo proje tanıtımı, gerçek arayüz görüntüleri ve seçilmiş teknik kesitler içerir. Tam kaynak kodu ayrı, private bir depoda tutulur; bu depo çalıştırılabilir bir dağıtım değildir.

## Ne yapar?

- Desteklenen ürün sayfalarından özellik çıkarır; PDF metinlerini ve görselleri OCR ile okur. Elle veri girişi de desteklenir.
- Özellikleri kategori sözlüğüne göre eşleştirir ve birimleri normalleştirir. Eksik bilgi, “özellik yok” olarak değerlendirilmez.
- Kaynağı ve okunan değeri gösterir; OCR sonuçları ve çelişkili bilgiler için kullanıcı kontrolü sunar.
- Seçilen satırlara verilen 1–10 puanlardan karşılaştırma sonucu üretir. Sonuç, kullanıcının kişisel tercihlerine bağlıdır.
- Karşılaştırmaları kaydeder; salt okunur paylaşım bağlantıları oluşturabilir ve iptal edebilir.

## Uygulamadan üç ekran

Görüntüler uygulamanın gerçek ekran kayıtlarından seçilmiştir: çalışma alanı 26 Kasım 2026 tarihli canlı arayüzden, puanlama ve sonuç ekranları 26–27 Ekim 2026 tarihli yerel doğrulama oturumlarından alınmıştır. Karşılaştırmalarda uygulamanın örnek verileri kullanılır; bunlar gerçek ürün veya güncel fiyat bilgisi değildir. Arayüz görselleri üretilmemiş veya yeniden çizilmemiştir; tema sürümleri farklıdır.

### 1. Çalışma alanı

![Kategori seçimi ve karşılaştırma başlangıcı](assets/screenshots/01-workspace.jpg)

### 2. Özellikleri inceleme ve puanlama

![Özelliklerin yan yana incelenmesi ve puanlanması](assets/screenshots/02-comparison.jpg)

### 3. Karşılaştırma sonucu

![Kullanıcının puanlarına göre oluşan karşılaştırma sonucu](assets/screenshots/03-result.jpg)

## Teknik yapı

```mermaid
flowchart LR
    UI[Next.js · React · TypeScript] --> Proxy[Sunucu taraflı API geçidi]
    Proxy --> API[Spring Boot REST API]
    API --> DB[(PostgreSQL · Flyway)]
    API --> Jobs[Veritabanı tabanlı iş kuyruğu]
    Jobs --> HTML[HTML ve JSON-LD okuma]
    Jobs --> Docs[PDFBox · Tesseract OCR alt süreci]
    HTML --> Normalize[Kategori ve değer normalleştirme]
    Docs --> Normalize
    Normalize --> Core[Karşılaştırma çekirdeği]
    API --> Files[Özel dosya depolama]
```

- **Arayüz:** Next.js, React ve TypeScript; kaynak ekleme, doğrulama, tablo ve sonuç akışı. Tarayıcı aynı kökenli API geçidiyle konuşur.
- **Backend:** Java 21 / Spring Boot; istek doğrulama, JDBC ile veri erişimi, sürümlenen karşılaştırmalar ve durumları takip edilen veri çıkarma işleri. OCR ayrı, süre ve bellek sınırı olan bir Java sürecinde çalışır.
- **Veri ve erişim:** PostgreSQL ve Flyway; karşılaştırma, kaynak, düzeltme ve iş kayıtları. Düzenleme/paylaşım anahtarları veritabanında özetlenmiş olarak saklanır; dosyalar özel depolamadan sunulur.
- **Yayın ve test:** Vercel üzerinde arayüz, Render üzerinde Docker API, Supabase üzerinde PostgreSQL ve dosya depolama. GitHub Actions; backend/API testleri, frontend testleri, üretim derlemesi ve Linux konteyner/OCR kontrolünü çalıştırır.

## Seçilmiş teknik kesitler

| Örnek | Gösterdiği yaklaşım |
| --- | --- |
| [Java veri modeli](code-samples/Fact.java) | Değer ve veri durumunu birlikte taşıyan, oluşturulurken doğrulanan model |
| [TypeScript istek yönetimi](code-samples/resilient-fetch.ts) | Güvenli okumalarda sınırlı tekrar; sonucu belirsiz yazma isteğini tekrarlamama |
| [PostgreSQL iş seçimi](code-samples/claim-job.sql) | İşlem içinde `FOR UPDATE SKIP LOCKED` ile iş ayırma |
| [JUnit davranış testi](code-samples/MissingFactTest.java) | Eksik bilginin “yok” bilgisine dönüştürülmediğini denetleme |

Toplam **62 satır**, üretimden kısaltılmış kesitler ve açıkça belirtilmiş uyarlamalardır. Tam uygulama, altyapı ayarları veya erişim bilgileri paylaşılmaz.

## Demo sınırları

Link okuma, sitenin erişim politikasına ve yardımcı okuyucu kotasına bağlıdır; her mağazada garanti edilmez. OCR çıktıları kontrol gerektirebilir. Ücretsiz barındırma nedeniyle ilk istek gecikebilir veya servis geçici olarak erişilemeyebilir. Oturum anahtarları aynı tarayıcıda saklandığından tarayıcı verileri temizlendiğinde düzenleme erişimi kaybolabilir.
