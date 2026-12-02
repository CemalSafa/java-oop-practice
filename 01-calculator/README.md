# 01 - Hesap Makinesi

Java ile yazılmış, konsol üzerinden menüyle çalışan bir hesap makinesi. Nesne yönelimli programlamanın (OOP) temel kavramlarını pratik etmek için hazırlandı.

## Özellikler

- Toplama, çıkarma, çarpma, bölme
- Üs alma ve mod alma
- Karekök alma
- Son sonucu gösterme
- İşlem geçmişini listeleme
- İşlem geçmişini `gecmis.txt` dosyasına kaydetme
- Hatalı girişlere karşı kontrol (sıfıra bölme, negatif sayının karekökü, sayı yerine harf girilmesi vb.)

## Proje Yapısı

```
01-calculator/
├── Calculator.java   # Hesaplama mantığı, son sonuç ve işlem geçmişi
└── Main.java         # Konsol menüsü ve kullanıcı etkileşimi
```

### `Calculator`

Tüm hesaplama işlemlerini yapan sınıf. Her işlem sonucu `lastResult` alanına yazar ve geçmişe bir kayıt ekler.

| Metot | Açıklama |
|---|---|
| `add(a, b)` | Toplama |
| `subtract(a, b)` | Çıkarma |
| `multiply(a, b)` | Çarpma |
| `divide(a, b)` | Bölme (`b == 0` ise hata fırlatır) |
| `power(a, b)` | Üs alma |
| `mod(a, b)` | Mod alma (`b == 0` ise hata fırlatır) |
| `squareRoot(x)` | Karekök (`x < 0` ise hata fırlatır) |
| `getLastResult()` | Son sonucu döndürür |
| `getHistory()` | İşlem geçmişini döndürür |
| `saveHistoryToFile(fileName)` | Geçmişi dosyaya yazar (geçmiş boşsa hata fırlatır) |

### `Main`

Kullanıcıya menüyü gösterir, `Scanner` ile girdi alır ve seçilen işlemi `Calculator` nesnesine yaptırır. Oluşan hataları yakalayıp kullanıcıya anlaşılır bir mesaj gösterir, program çökmeden devam eder.

## Çalıştırma

Java (JDK 14 veya üzeri) kurulu olmalıdır. `01-calculator` klasöründe:

```powershell
javac Calculator.java Main.java
```

```powershell
java Main
```

## Menü

```
=== Hesap Makinesi ===
1. Toplama
2. Çıkarma
3. Çarpma
4. Bölme
5. Üs alma
6. Mod alma
7. Karekök alma
8. Son sonucu göster
9. İşlem geçmişini göster
10. Geçmişi dosyaya kaydet
0. Çıkış
```

## Örnek Kullanım

```
Seçiminiz: 1
Birinci sayı: 5
İkinci sayı: 3
Sonuç: 8.0

Seçiminiz: 4
Birinci sayı: 10
İkinci sayı: 0
Hata: Sıfıra bölünmez!

Seçiminiz: 9
--- İşlem Geçmişi ---
5.0 + 3.0 = 8.0
```

## Öğrenilen Konular

- Sınıf ve nesne oluşturma
- Kapsülleme (`private` alanlar ve getter metotları)
- `ArrayList` ile veri saklama
- Exception fırlatma ve yakalama (`IllegalArgumentException`, `IllegalStateException`, `InputMismatchException`)
- `try-with-resources` ile dosyaya yazma (`FileWriter`)
- `Scanner` ile kullanıcıdan girdi alma
- Switch expression (`case ->`)
