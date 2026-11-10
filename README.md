# java-project — Sistem Perpustakaan Sederhana

Proyek Java kecil untuk menguji sistem visualisasi graf heterogen (PG, CLG, CG, CFG)
beserta fitur pembanding versi. Riwayat commit sengaja dibuat bertahap supaya setiap
versi memperlihatkan perubahan pada tingkat yang berbeda.

## Menjalankan

```bash
javac -d out $(find src -name "*.java")
java -cp out library.app.LibraryApp
```

## Riwayat versi

| Versi | Perubahan utama |
|---|---|
| v1 | Katalog awal: `Item` (abstrak), `Book`, `Member`, `Repository<T>`, `ItemRepository`, `MemberRepository`, `CatalogService`, `LibraryApp` |
| v2 | Peminjaman: antarmuka `Borrowable` (diimplementasikan `Book`), `Loan`, `LoanService`, package baru `library.exception` (`LibraryException extends Exception`, `ItemNotAvailableException`) |
| v3 | Jenis koleksi baru `Magazine` (tidak dapat dipinjam) dan `Dvd` (`extends Item implements Borrowable`); denda keterlambatan lewat antarmuka `FineCalculator` dan `StandardFineCalculator`; `LoanService.returnItem` kini mengembalikan denda |
| v4 | Refaktor hierarki: kelas abstrak baru `PrintedItem` di antara `Item` dan `Book`/`Magazine`; enum `MemberType` dengan batas pinjaman per jenis anggota (`switch`); package baru `library.util` (`Validator`, cek ISBN-13); pencarian judul tidak peka huruf besar-kecil dan overload `searchByTitle(String, int)` |
| v5 | Package baru `library.reservation` (`Reservation`, `ReservationService` dengan antrean, antarmuka `Notifier` dan `ConsoleNotifier`) dan `library.report` (`ReportGenerator`); antarmuka `Identifiable` (`Borrowable extends Identifiable`); kelas `Dvd` dan `CatalogService.addDvd` dihapus; `CatalogService.printCatalog` diganti `ReportGenerator.catalogReport` |
| v6 | Perubahan kecil di satu metode saja: dosen (`MemberType.LECTURER`) membayar setengah denda di `StandardFineCalculator.calculateFine`. Graf package dan kelas tidak berubah; pada CG hanya bertambah pemanggilan `Loan.getMember` dan `Member.getType` dari `calculateFine`; perubahan utamanya ada pada CFG metode tersebut |
