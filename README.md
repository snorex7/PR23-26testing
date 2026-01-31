# FinalSurge UI тесты

## Сайт
- https://log.finalsurge.com/

## Чек-лист
- ✅ Пустая форма регистрации → обязательные поля (This field is required.)
- ✅ Невалидный email (not-an-email) → ошибка Please enter a valid email address.
- ✅ Короткий/невалидный пароль (123) → ошибка политики пароля
- ✅ Несовпадение паролей → ошибка The passwords you entered did not match
- ✅ Повторная регистрация с тем же email → ошибка There is already a user account associated with this Email Address. Please retrieve your password or create an account with a different address.
- ✅ Индикатор сложности пароля: только цифры 52 → Weak (без submit)
- ✅ Имя/фамилия из пробелов → обязательность поля
- ✅ Email с пробелом → ошибка валидности email
- ✅ Email с кириллицей → успешная регистрация