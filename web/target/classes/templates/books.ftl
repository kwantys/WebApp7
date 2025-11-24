<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Список книг - Guestbook</title>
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
        <h2>Список книг</h2>

        <#-- Success/Error Messages -->
        <#if successMessage??>
            <div class="alert alert-success">${successMessage}</div>
        </#if>
        <#if errorMessage??>
            <div class="alert alert-error">${errorMessage}</div>
        </#if>

        <#-- Search Form -->
        <div class="search-box">
            <form action="/books" method="get">
                <input type="text" 
                       name="q" 
                       value="${searchQuery!''}"
                       placeholder="Пошук за назвою або автором..."
                       class="search-input">
                <button type="submit" class="btn-primary">🔍 Шукати</button>
                <a href="/books" class="btn-secondary">✖️ Очистити</a>
            </form>
        </div>

        <#-- Statistics -->
        <div class="stats">
            Всього книг: <strong>${totalElements}</strong>
        </div>

        <#-- Books List -->
        <#if books?size == 0>
            <div class="empty-state">
                <p>📚 Немає книг у каталозі</p>
                <p>Додайте першу книгу використовуючи форму</p>
            </div>
        <#else>
            <div class="books-grid">
                <#list books as book>
                    <div class="book-card">
                        <h3>
                            <a href="/books/${book.id}">${book.title}</a>
                        </h3>
                        <p><strong>Автор:</strong> ${book.author}</p>
                        <#if book.pubYear??>
                            <p><strong>Рік видання:</strong> ${book.pubYear?c}</p>
                        </#if>
                        <p class="book-meta">
                            <span>Додано:</span>
                            <span>${book.createdAt?datetime?string("dd.MM.yyyy HH:mm")}</span>
                        </p>
                        <a href="/books/${book.id}" class="btn-link">Деталі</a>
                    </div>
                </#list>
            </div>
        </#if>

        <#-- Pagination -->
        <#if totalPages gt 1>
            <div class="pagination">
                <#if hasPrevious>
                    <a href="/books?page=${currentPage - 1}&q=${searchQuery!''}" 
                       class="btn-secondary">← Попередня</a>
                </#if>
                
                <span class="page-info">
                    Сторінка <strong>${currentPage + 1}</strong> з <strong>${totalPages}</strong>
                </span>
                
                <#if hasNext>
                    <a href="/books?page=${currentPage + 1}&q=${searchQuery!''}" 
                       class="btn-secondary">Наступна →</a>
                </#if>
            </div>
        </#if>
    </main>

    <footer class="footer">
        <div class="container">
            <p>Лабораторна робота 7 - Spring Boot + FreeMarker + Email</p>
            <p>© 2025 Guestbook Application</p>
        </div>
    </footer>
</body>
</html>
