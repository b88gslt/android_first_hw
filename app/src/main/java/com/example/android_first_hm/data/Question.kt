package com.example.android_first_hm.data

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

object QuizRepository {
    val questions = listOf(
        Question(
            id = 1,
            text = "Что такое Kotlin?",
            options = listOf(
                "Язык программирования для веб-разработки",
                "Современный язык программирования для JVM, Android и других платформ",
                "Фреймворк для мобильной разработки",
                "База данных"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            id = 2,
            text = "Какой ключевое слово используется для объявления неизменяемой переменной в Kotlin?",
            options = listOf(
                "var",
                "let",
                "val",
                "const"
            ),
            correctAnswerIndex = 2
        ),
        Question(
            id = 3,
            text = "Что такое null safety в Kotlin?",
            options = listOf(
                "Возможность использовать null везде",
                "Система типов, предотвращающая NullPointerException",
                "Автоматическое удаление null значений",
                "Специальный оператор для работы с null"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            id = 4,
            text = "Какой оператор используется для безопасного вызова в Kotlin?",
            options = listOf(
                "?.",
                "!!",
                "?:",
                "??"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            id = 5,
            text = "Что такое data class в Kotlin?",
            options = listOf(
                "Класс для работы с базами данных",
                "Класс, автоматически генерирующий equals, hashCode, toString и другие методы",
                "Класс для хранения данных в памяти",
                "Специальный тип коллекции"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            id = 6,
            text = "Как объявить функцию расширения в Kotlin?",
            options = listOf(
                "fun Class.functionName()",
                "fun functionName(Class)",
                "fun Class::functionName()",
                "fun functionName() extends Class"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            id = 7,
            text = "Что такое sealed class в Kotlin?",
            options = listOf(
                "Класс, который нельзя наследовать",
                "Класс с ограниченным набором подклассов, известных на этапе компиляции",
                "Класс для работы с файлами",
                "Приватный класс"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            id = 8,
            text = "Какой тип функции используется для ленивой инициализации в Kotlin?",
            options = listOf(
                "lazy()",
                "lateinit",
                "init()",
                "defer()"
            ),
            correctAnswerIndex = 0
        ),
        Question(
            id = 9,
            text = "Что такое coroutine в Kotlin?",
            options = listOf(
                "Способ создания потоков",
                "Легковесный поток для асинхронного программирования",
                "Тип коллекции",
                "Способ обработки ошибок"
            ),
            correctAnswerIndex = 1
        ),
        Question(
            id = 10,
            text = "Какой оператор используется для проверки типа в Kotlin?",
            options = listOf(
                "instanceof",
                "is",
                "typeof",
                "type"
            ),
            correctAnswerIndex = 1
        )
    )
}

