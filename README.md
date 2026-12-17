# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Кино театрын тасалбарын үнийн логик (TicketPricing) — спецификацитай,
гэхдээ хэрэгжүүлэлтэд ХЭД ХЭДЭН алдаа нуугдсан.

## Урсгал

1. **Тест дизайн** — `test-design.md`-д EP/BVA хүснэгт бөглөх
2. **Репо + CI** — branch protection, гурван хаалгатай `mvn -B verify`
3. **PR #1** — спецификациас тестүүд бичих → улаан → алдаа баримтжуулж засах → ногоон
4. **PR #2** — PIT mutation score хэмжиж сайжруулах
5. **Review** — `review-checklist.md`-ээр

## Командууд

```bash
mvn verify                                     # 3 хаалга: checkstyle + тест + хамралт(80%)
mvn test-compile org.pitest:pitest-maven:mutationCoverage   # тайлан: target/pit-reports/index.html (test-compile-гүй бол «No mutations found»)
```

Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## PR #1 — Илрүүлсэн алдааны бүртгэл

EP болон BVA аргаар боловсруулсан 37 шинэ тестийг
анхны 8 тесттэй хамт ажиллуулахад нийт 45 тестээс
37 нь амжилттай, 8 нь амжилтгүй болсон.

| ID | Кодын байрлал | Спецификаци | Илрүүлсэн тест | Хүлээгдсэн | Бодит | Алдааны төрөл |
|---|---|---|---|---:|---:|---|
| B01 | basePrice: age <= 6 | 6–17 насны үнэ 5000 | basePriceAtBoundaries(6, 5000) | 5000 | 0 | Boundary error |
| B02 | basePrice: age > 65 | 65–120 насны үнэ 4000 | basePriceAtBoundaries(65, 4000) | 4000 | 10000 | Boundary error |
| B03 | finalPrice: price / 20 | Амралтын өдөр 20% нэмэгдэнэ | finalPriceAtBoundaries(18, true, 1, 12000) | 12000 | 10500 | Calculation error |

### Алдааны нотолгоо

- B01: TicketPricingSpecTest.basePriceAtBoundaries:37 expected: <5000> but was: <0>
- B02: TicketPricingSpecTest.basePriceAtBoundaries:37 expected: <4000> but was: <10000>
- B03: TicketPricingSpecTest.finalPriceAtBoundaries:72 expected: <12000> but was: <10500>

Дэлгэрэнгүй үр дүн: [mvn-test-red.txt](results/mvn-test-red.txt).

