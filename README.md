# Guestbook Spring Boot - Лабораторна робота 7

## Тема: Шаблонізація з FreeMarker та формування HTML-листів (Gmail SMTP)

### Структура проєкту

```
guestbook-lab7/
├── pom.xml                              # Parent POM
├── README.md                            # Цей файл
│
├── core/                                # Модуль бізнес-логіки (без змін)
│   └── ...
│
├── persistence/                         # Модуль доступу до даних (без змін)
│   └── ...
│
└── web/                                 # Веб-модуль з FreeMarker + Email
    ├── pom.xml                          # З залежностями FreeMarker і Mail
    └── src/main/
        ├── java/com/guestbook/
        │   ├── GuestbookApplication.java
        │   ├── config/
        │   │   └── EmailFreemarkerConfig.java     # Конфігурація email шаблонів
        │   ├── controller/
        │   │   ├── BookController.java            # + виклик MailService
        │   │   └── HomeController.java
        │   └── service/
        │       ├── EmailTemplateProcessor.java    # Обробка FreeMarker шаблонів
        │       └── MailService.java               # Надсилання email через Gmail
        └── resources/
            ├── application.yaml                   # + налаштування Mail
            ├── templates/                         # FreeMarker веб-шаблони
            │   ├── books.ftl                      # Список книг
            │   └── book-form.ftl                  # Форма додавання
            ├── mail-templates/                    # FreeMarker email шаблони
            │   └── new_book.ftl                   # Email про нову книгу 
            └── static/
                ├── css/
                │   └── style.css
                └── img/
                    └── logo.png                   # Логотип для email
```


## Швидкий старт

### 1. Налаштування Gmail

**Крок 1:** Увімкніть двофакторну автентифікацію  
https://myaccount.google.com/security

**Крок 2:** Створіть App Password  
https://myaccount.google.com/apppasswords

**Крок 3:** Скопіюйте 16-символьний пароль

### 2. Налаштування проєкту

Відредагуйте `application.yaml`:

```yaml
spring:
  mail:
    username: YOUR_GMAIL@gmail.com
    password: xxxx xxxx xxxx xxxx  # App Password

mail:
  recipient: your-email@gmail.com
```

### 3. Збірка та запуск

```bash
# Розпакувати
unzip guestbook-lab7.zip
cd guestbook-lab7

# Зібрати
mvn clean install

# Запустити
cd web
mvn spring-boot:run
```



## Структура URL

```
GET  /                          -> redirect:/books
GET  /books                     -> Список книг (books.ftl)
GET  /books/add                 -> Форма додавання (book-form.ftl)
POST /books/add                 -> Збереження + Email 
GET  /books/{id}                -> Деталі книги
POST /books/{id}/comments       -> Додати коментар
POST /books/{bookId}/comments/{commentId}/delete -> Видалити коментар
```


## Технології

- **Spring Boot 3.2.0** - Фреймворк
- **Spring MVC** - Web MVC
- **FreeMarker** - Template Engine
- **Spring Mail** - Email надсилання
- **Gmail SMTP** - Email сервер
- **Spring JDBC** - Доступ до даних
- **H2 Database 2.2.224** - Вбудована БД

## Переваги FreeMarker

1. **Потужний синтаксис** - макроси, функції, умови
2. **Універсальність** - веб + email шаблони
3. **Безпека** - автоматичне екранування HTML
4. **Продуктивність** - швидкий рендеринг
5. **Гнучкість** - підтримка кастомних функцій

## Відмінності від Lab 6 (Thymeleaf)

| Аспект | Lab 6 (Thymeleaf) | Lab 7 (FreeMarker) |
|--------|-------------------|-------------------|
| Шаблони | .html з th: | .ftl з ${} та <#> |
| Синтаксис | th:text="${var}" | ${var} |
| Цикли | th:each | <#list> |
| Умови | th:if | <#if> |
| Email |  |  Gmail SMTP |
| i18n |  Вбудована | Можлива |

## Вимоги

- Java 21
- Maven 3.6+
- Gmail акаунт з 2FA
- App Password
- Порт 8080 вільний


