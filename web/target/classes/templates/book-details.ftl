<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${book.title} - Guestbook</title>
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
        <div class="breadcrumb">
            <a href="/books">Книги</a> / ${book.title}
        </div>

        <#if successMessage??>
            <div class="alert alert-success">${successMessage}</div>
        </#if>
        <#if errorMessage??>
            <div class="alert alert-error">${errorMessage}</div>
        </#if>

        <div class="book-details-card">
            <h1>${book.title}</h1>
            
            <div class="book-info">
                <p><strong>Автор:</strong> ${book.author}</p>
                <#if book.pubYear??>
                    <p><strong>Рік видання:</strong> ${book.pubYear?c}</p>
                </#if>
                <p><strong>Додано:</strong> ${book.createdAt?datetime?string("dd MMMM yyyy, HH:mm")}</p>
            </div>

            <div class="book-actions">
                <a href="/books" class="btn-secondary">← Назад до списку</a>
            </div>
        </div>

        <div class="comments-section">
            <h2>💬 Коментарі</h2>

            <#if comments?size == 0>
                <div class="empty-state">
                    <p>Коментарів ще немає. Будьте першим!</p>
                </div>
            <#else>
                <div class="comments-list">
                    <#list comments as comment>
                        <div class="comment-card">
                            <div class="comment-header">
                                <strong class="comment-author">${comment.author}</strong>
                                <span class="comment-date">${comment.createdAt?datetime?string("dd.MM.yyyy HH:mm")}</span>
                            </div>
                            
                            <div class="comment-text">${comment.text}</div>
                            
                            <#if comment.canBeDeleted()>
                                <div class="comment-actions">
                                    <form action="/books/${book.id}/comments/${comment.id}/delete" 
                                          method="post" 
                                          style="display: inline;"
                                          onsubmit="return confirm('Видалити цей коментар?');">
                                        <button type="submit" class="btn-delete">🗑️ Видалити</button>
                                    </form>
                                </div>
                            <#else>
                                <div class="comment-info">
                                    <small>Видалити можна лише протягом 24 годин</small>
                                </div>
                            </#if>
                        </div>
                    </#list>
                </div>
            </#if>

            <div class="add-comment-form">
                <h3>Додати коментар</h3>
                
                <form action="/books/${book.id}/comments" method="post" class="comment-form">
                    <div class="form-group">
                        <label for="author">Ваше ім'я <span class="required">*</span></label>
                        <input type="text" 
                               id="author"
                               name="author" 
                               placeholder="Введіть ваше ім'я"
                               class="form-input"
                               maxlength="64"
                               required>
                    </div>

                    <div class="form-group">
                        <label for="text">Коментар <span class="required">*</span></label>
                        <textarea id="text"
                                  name="text" 
                                  placeholder="Напишіть ваш відгук..."
                                  class="form-textarea"
                                  maxlength="1000"
                                  rows="5"
                                  required></textarea>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn-primary">Додати коментар</button>
                    </div>
                </form>
            </div>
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
