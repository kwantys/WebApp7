<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Нова книга в каталозі</title>
</head>
<body style="margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f4f4;">
<table width="100%" cellpadding="0" cellspacing="0" style="background-color: #f4f4f4; padding: 20px 0;">
    <tr>
        <td align="center">
            <table width="600" cellpadding="0" cellspacing="0" style="background-color: #ffffff; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1);">

                <#-- Header with Logo -->
                <tr>
                    <td style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); padding: 30px; border-radius: 10px 10px 0 0; text-align: center;">
                        <img src="https://raw.githubusercontent.com/VladPiatachenko/MPF_Labs/lab7-freemaker/web/src/main/resources/static/img/logo.png"
                             style="width: 120px; margin-bottom: 15px;"
                             alt="BookApp Logo">
                        <h1 style="color: #ffffff; margin: 0; font-size: 28px; font-weight: 600;">
                            📚 Гостьова книга
                        </h1>
                        <p style="color: #ffffff; margin: 5px 0 0 0; font-size: 14px; opacity: 0.9;">
                            Повідомлення про нову книгу
                        </p>
                    </td>
                </tr>

                <#-- Main Content -->
                <tr>
                    <td style="padding: 40px 30px;">

                        <#-- Announcement Box -->
                        <div style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                                        padding: 20px;
                                        border-radius: 8px;
                                        margin-bottom: 30px;
                                        text-align: center;">
                            <h2 style="color: #ffffff; margin: 0 0 10px 0; font-size: 24px;">
                                🎉 Нова книга додана до каталогу!
                            </h2>
                        </div>

                        <#-- Book Details Card -->
                        <div style="background: #f8f9fa;
                                        border-left: 4px solid #667eea;
                                        padding: 25px;
                                        border-radius: 8px;
                                        margin-bottom: 20px;">

                            <#-- Title -->
                            <p style="margin: 0 0 15px 0;">
                                    <span style="color: #666; font-size: 14px; text-transform: uppercase; letter-spacing: 0.5px;">
                                        Назва книги
                                    </span><br>
                                <span style="color: #333; font-size: 22px; font-weight: 600; line-height: 1.4;">
                                        ${title}
                                    </span>
                            </p>

                            <#-- Author -->
                            <p style="margin: 0 0 15px 0;">
                                    <span style="color: #666; font-size: 14px;">
                                        <strong>✍️ Автор:</strong>
                                    </span>
                                <span style="color: #333; font-size: 16px;">
                                        ${author}
                                    </span>
                            </p>

                            <#-- Year -->
                            <#if year?? && year != 0>
                                <p style="margin: 0 0 15px 0;">
                                        <span style="color: #666; font-size: 14px;">
                                            <strong>📅 Рік видання:</strong>
                                        </span>
                                    <span style="color: #333; font-size: 16px;">
                                            ${year?c}
                                        </span>
                                </p>
                            </#if>

                            <#-- Rare Book Warning -->
                            <#if year?? && year != 0 && year < 2000>
                                <div style="background: #fff3cd;
                                                border: 2px solid #ffc107;
                                                border-radius: 6px;
                                                padding: 12px 15px;
                                                margin-top: 15px;">
                                    <p style="margin: 0; color: #856404; font-weight: 600; font-size: 14px;">
                                        ⭐ <strong>Раритетне видання!</strong>
                                    </p>
                                    <p style="margin: 5px 0 0 0; color: #856404; font-size: 13px;">
                                        Ця книга видана до 2000 року і є цінним екземпляром каталогу.
                                    </p>
                                </div>
                            </#if>

                            <#-- Date Added -->
                            <p style="margin: 15px 0 0 0; padding-top: 15px; border-top: 1px solid #dee2e6;">
                                    <span style="color: #999; font-size: 13px;">
                                        🕐 Додано: ${added}
                                    </span>
                            </p>
                        </div>

                        <#-- Call to Action Button -->
                        <div style="text-align: center; margin: 30px 0;">
                            <a href="http://localhost:8080/books"
                               style="display: inline-block;
                                          background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                                          color: #ffffff;
                                          text-decoration: none;
                                          padding: 15px 40px;
                                          border-radius: 8px;
                                          font-weight: 600;
                                          font-size: 16px;
                                          box-shadow: 0 4px 6px rgba(102, 126, 234, 0.4);">
                                📖 Переглянути всі книги
                            </a>
                        </div>

                        <#-- Info Box -->
                        <div style="background: #e7f3ff;
                                        border-left: 4px solid #2196F3;
                                        padding: 15px;
                                        border-radius: 6px;
                                        margin-top: 25px;">
                            <p style="margin: 0; color: #0d47a1; font-size: 14px; line-height: 1.6;">
                                💡 <strong>Підказка:</strong> Ви можете додавати коментарі до книг
                                та переглядати відгуки інших користувачів.
                            </p>
                        </div>

                    </td>
                </tr>

                <#-- Footer -->
                <tr>
                    <td style="background-color: #f8f9fa;
                                   padding: 25px 30px;
                                   border-radius: 0 0 10px 10px;
                                   text-align: center;
                                   border-top: 1px solid #dee2e6;">

                        <p style="margin: 0 0 10px 0; color: #667eea; font-weight: 600; font-size: 16px;">
                            📚 BookApp - Гостьова книга
                        </p>

                        <p style="margin: 0 0 15px 0; color: #666; font-size: 13px; line-height: 1.6;">
                            Лабораторна робота 7<br>
                            Spring Boot + FreeMarker + Gmail SMTP
                        </p>

                        <p style="margin: 0; color: #999; font-size: 12px;">
                            © 2025 BookApp. Всі права захищені.
                        </p>

                        <div style="margin-top: 15px; padding-top: 15px; border-top: 1px solid #dee2e6;">
                            <p style="margin: 0; color: #999; font-size: 11px;">
                                Це автоматичне повідомлення. Будь ласка, не відповідайте на цей email.
                            </p>
                        </div>
                    </td>
                </tr>

            </table>
        </td>
    </tr>
</table>
</body>
</html>