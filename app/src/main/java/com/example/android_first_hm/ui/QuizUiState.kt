package com.example.android_first_hm.ui

import com.example.android_first_hm.data.Question

data class QuizUiState(
    val currentQuestionIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val correctAnswersCount: Int = 0,
    val isQuizCompleted: Boolean = false,
    val questions: List<Question> = emptyList()
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentQuestionIndex)
    
    val totalQuestions: Int
        get() = questions.size
    
    val isLastQuestion: Boolean
        get() = currentQuestionIndex >= questions.size - 1
    
    val percentage: Int
        get() = if (totalQuestions > 0) {
            (correctAnswersCount * 100) / totalQuestions
        } else 0
}

data class QuizResult(
    val correctAnswers: Int,
    val totalQuestions: Int,
    val percentage: Int,
    val comment: String
) {
    companion object {
        fun fromState(state: QuizUiState): QuizResult {
            val percentage = state.percentage
            val comment = when {
                percentage < 50 -> "Нужно больше практики! Продолжайте изучать Kotlin."
                percentage < 80 -> "Хороший результат! Вы на правильном пути."
                else -> "Отлично! Вы отлично знаете основы Kotlin!"
            }
            return QuizResult(
                correctAnswers = state.correctAnswersCount,
                totalQuestions = state.totalQuestions,
                percentage = percentage,
                comment = comment
            )
        }
    }
}

