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
