# Практична робота №1

Консольний інтернет-магазин на Java. Каталог товарів, пошук, кошик та історія замовлень.

## Запуск

Потрібні JDK 21 і Maven. В IntelliJ IDEA відкрийте `pom.xml` як Maven-проєкт, дочекайтеся завантаження залежностей і запустіть `PR1.Main`.

Через термінал:

```sh
mvn clean package
java -cp target/classes PR1.Main
```

## Lombok

У `Category` і `Product` використано `@Getter`, `@Setter`, `@AllArgsConstructor`; у `Cart` — `@NoArgsConstructor`; у `Order` — `@Getter` та `@Setter` для статусу. Конструктор `Order(Cart)` і метод `Cart.getProducts()` залишено власними, бо вони виконують додаткову логіку. Методам `toString()` залишено український формат.
