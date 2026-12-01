# Kod örnekleri / Code samples

Bu dört kısa kesit, private uygulamadan seçilmiş mühendislik yaklaşımlarını gösterir. Uygulamanın tamamını çalıştırmaz; yapılandırma veya erişim bilgisi içermez.

These four short excerpts illustrate selected engineering decisions from the private application. They do not run the full application or contain configuration or credentials.

| Dosya / File | Köken ve kapsam / Origin and scope |
| --- | --- |
| `Fact.java` | `ComparisonEngine` modelinin uyarlanmış kesiti. Paket kaldırıldı, iç enum record içine taşındı. / Adapted model; package omitted and status enum moved into the record. |
| `resilient-fetch.ts` | Üretimdeki fonksiyonun açıklaması kısaltılmış kesiti; tekrar davranışı aynı. / Production function with shortened commentary; retry behavior retained. |
| `claim-job.sql` | JDBC işlemindeki iş seçiminin sadeleştirilmiş gösterimi. `:claimed_id`, uygulamanın bağlayacağı parametredir; doğrudan psql betiği değildir. / Simplified JDBC transaction illustration; the application must bind `:claimed_id`. |
| `MissingFactTest.java` | Çekirdekteki eksik/yok ayrımına dayanan Showcase için yazılmış JUnit testi; üretim testinin birebir kopyası değildir. / JUnit test written for this showcase to demonstrate an existing invariant, not an exact production test copy. |

Java modeli tek başına derlenebilir. JUnit 5 testi bu modele, TypeScript kesiti `Response` ve `Promise` türlerini sağlayan bir ortama ihtiyaç duyar. SQL örneği mevcut bir `extraction_job` tablosu ve uygulama tarafında bir işlem gerektirir. Örnekler tam mimari veya güvenlik uygulaması olarak sunulmaz.
