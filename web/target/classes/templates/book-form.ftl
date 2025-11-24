<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Додати книгу - Guestbook</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <header class="header">
        <div class="container">
            <h1>📚 Гостьова книга</h1>
            <p>Каталог книг з коментарями</p>
            <nav>
                <a href="/books" class="nav-link">Книги</a>
                <a href="/books/add" class="btn-primary">Додати книгу</a>
            </nav>
        </div>
    </header>

    <main class="container">
        <div class="form-container">
            <h2>➕ Додати нову книгу</h2>

            <#-- Error Messages -->
            <#if errorMessage??>
                <div class="alert alert-error">${errorMessage}</div>
            </#if>

            <#-- Spring Boot використовує SpringMacroRequestContext для доступу до помилок валідації -->
            <#-- Але в базовому FreeMarker ми показуємо помилки вручну -->

            <form action="/books/add" method="post" class="book-form">
                <#-- Title Field -->
                <div class="form-group">
                    <label for="title">
                        Назва книги <span class="required">*</span>
                    </label>
                    <input type="text" 
                           id="title"
                           name="title" 
                           value="${book.title!''}"
                           placeholder="Введіть назву книги"
                           class="form-input"
                           maxlength="255"
                           required>
                </div>

                <#-- Author Field -->
                <div class="form-group">
                    <label for="author">
                        Автор <span class="required">*</span>
                    </label>
                    <input type="text" 
                           id="author"
                           name="author" 
                           value="${book.author!''}"
                           placeholder="Введіть ім'я автора"
                           class="form-input"
                           maxlength="255"
                           required>
                </div>

                <#-- Publication Year Field -->
                <div class="form-group">
                    <label for="pubYear">Рік видання</label>
                    <input type="number" 
                           id="pubYear"
                           name="pubYear" 
                           <#if book.pubYear??>value="${book.pubYear?c}"</#if>
                           placeholder="2024"
                           class="form-input"
                           min="1000"
                           max="2025">
                </div>

                <#-- Form Actions -->
                <div class="form-actions">
                    <button type="submit" class="btn-primary">
                        💾 Зберегти та надіслати Email
                    </button>
                    <a href="/books" class="btn-secondary">Скасувати</a>
                </div>

                <div class="info-box">
                    <p>ℹ️ При збереженні книги буде автоматично надіслано email повідомлення.</p>
                </div>
            </form>
        </div>
    </main>

    <footer class="footer">
        <div class="container">
            <p>Лабораторна робота 7 - Spring Boot + FreeMarker + Email</p>
            <p>© 2025 Guestbook Application</p>
        </div>
    </footer>
</body>
</html>
