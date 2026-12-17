# Лаб 16 — Тест дизайн

## 1. Equivalence Partitioning (EP)

### basePrice(age)

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 |
| E4 | Том хүн | 18 <= age <= 64 | 10000 |
| E5 | Ахмад | 65 <= age <= 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

### finalPrice(age, weekend, groupSize)

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Ажлын өдөр | weekend = false | Нэмэгдэлгүй |
| F2 | Амралтын өдөр | weekend = true | 20% нэмэгдэл |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Жижиг бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | 15% хөнгөлөлт |

## 2. Boundary Value Analysis (BVA)

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| -1 / 0 | -2, -1, 0, 1 | Хүчингүй нас болон багачуудын зааг |
| 5 / 6 | 4, 5, 6, 7 | Багачууд болон хүүхдийн зааг |
| 17 / 18 | 16, 17, 18, 19 | Хүүхэд болон том хүний зааг |
| 64 / 65 | 63, 64, 65, 66 | Том хүн болон ахмадын зааг |
| 120 / 121 | 119, 120, 121, 122 | Ахмад болон хүчингүй насны зааг |
| 0 / 1 | -1, 0, 1, 2 | Хүчингүй болон хүчинтэй бүлгийн зааг |
| 9 / 10 | 8, 9, 10, 11 | Бүлгийн хөнгөлөлтийн зааг |
| weekend | false, true | Амралтын өдрийн нэмэгдэл |

## 3. Тестийн төлөвлөгөө

### Суурь үнэ

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T01 | basePrice(-2) | IllegalArgumentException | E1 BVA |
| T02 | basePrice(-1) | IllegalArgumentException | E1 BVA |
| T03 | basePrice(0) | 0 | E2 BVA |
| T04 | basePrice(1) | 0 | E2 BVA |
| T05 | basePrice(4) | 0 | E2 BVA |
| T06 | basePrice(5) | 0 | E2 BVA |
| T07 | basePrice(6) | 5000 | E3 BVA |
| T08 | basePrice(7) | 5000 | E3 BVA |
| T09 | basePrice(16) | 5000 | E3 BVA |
| T10 | basePrice(17) | 5000 | E3 BVA |
| T11 | basePrice(18) | 10000 | E4 BVA |
| T12 | basePrice(19) | 10000 | E4 BVA |
| T13 | basePrice(63) | 10000 | E4 BVA |
| T14 | basePrice(64) | 10000 | E4 BVA |
| T15 | basePrice(65) | 4000 | E5 BVA |
| T16 | basePrice(66) | 4000 | E5 BVA |
| T17 | basePrice(119) | 4000 | E5 BVA |
| T18 | basePrice(120) | 4000 | E5 BVA |
| T19 | basePrice(121) | IllegalArgumentException | E6 BVA |
| T20 | basePrice(122) | IllegalArgumentException | E6 BVA |

### Эцсийн үнэ

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T21 | finalPrice(18,false,-1) | IllegalArgumentException | F3 BVA |
| T22 | finalPrice(18,false,0) | IllegalArgumentException | F3 BVA |
| T23 | finalPrice(18,false,1) | 10000 | F1/F4 BVA |
| T24 | finalPrice(18,false,2) | 10000 | F4 BVA |
| T25 | finalPrice(18,false,8) | 10000 | F4 BVA |
| T26 | finalPrice(18,false,9) | 10000 | F4 BVA |
| T27 | finalPrice(18,false,10) | 8500 | F5 BVA |
| T28 | finalPrice(18,false,11) | 8500 | F5 BVA |
| T29 | finalPrice(18,true,1) | 12000 | F2/F4 |
| T30 | finalPrice(18,true,9) | 12000 | F2/F4 BVA |
| T31 | finalPrice(18,true,10) | 10200 | F2/F5 BVA |
| T32 | finalPrice(18,true,11) | 10200 | F2/F5 BVA |
| T33 | finalPrice(5,true,10) | 0 | E2/F2/F5 |
| T34 | finalPrice(6,true,10) | 5100 | E3/F2/F5 |
| T35 | finalPrice(65,true,10) | 4080 | E5/F2/F5 |
| T36 | finalPrice(-1,false,1) | IllegalArgumentException | E1 |
| T37 | finalPrice(121,false,1) | IllegalArgumentException | E6 |

## 4. Хүлээгдэх үр дүнгийн тооцоолол

Амралтын өдрийн үнэ:

- Хүүхэд: 5000 + 5000 * 20 / 100 = 6000
- Том хүн: 10000 + 10000 * 20 / 100 = 12000
- Ахмад: 4000 + 4000 * 20 / 100 = 4800

Амралтын өдөр болон бүлгийн хөнгөлөлт:

- Хүүхэд: 6000 * 85 / 100 = 5100
- Том хүн: 12000 * 85 / 100 = 10200
- Ахмад: 4800 * 85 / 100 = 4080

Тестийн хүлээгдэх үр дүнг TicketPricing.java
файлын Javadoc спецификацид үндэслэн тодорхойлов.
