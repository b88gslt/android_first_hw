package com.example.android_first_hm.ui

import com.example.android_first_hm.data.QuizRepository

class QuizStateHolder(
    private val getState: () -> QuizUiState,
    private val updateState: (QuizUiState) -> Unit
) {
    fun selectAnswer(answerIndex: Int) {
        val uiState = getState()
        updateState(uiState.copy(selectedAnswerIndex = answerIndex))
    }
    
    fun nextQuestion() {
        val uiState = getState()
        val currentQuestion = uiState.currentQuestion
        
        if (currentQuestion != null && uiState.selectedAnswerIndex != null) {
            val isCorrect = uiState.selectedAnswerIndex == currentQuestion.correctAnswerIndex
            val newCorrectCount = if (isCorrect) {
                uiState.correctAnswersCount + 1
            } else {
                uiState.correctAnswersCount
            }
            
            if (uiState.isLastQuestion) {
                updateState(uiState.copy(
                    isQuizCompleted = true,
                    correctAnswersCount = newCorrectCount
                ))
            } else {
                updateState(uiState.copy(
                    currentQuestionIndex = uiState.currentQuestionIndex + 1,
                    selectedAnswerIndex = null,
                    correctAnswersCount = newCorrectCount
                ))
            }
        }
    }
    
    fun resetQuiz() {
        updateState(
            QuizUiState(
                currentQuestionIndex = -1,
                selectedAnswerIndex = null,
                correctAnswersCount = 0,
                isQuizCompleted = false,
                questions = QuizRepository.questions
            )
        )
    }
    
    fun startQuiz() {
        updateState(
            QuizUiState(
                currentQuestionIndex = 0,
                selectedAnswerIndex = null,
                correctAnswersCount = 0,
                isQuizCompleted = false,
                questions = QuizRepository.questions
            )
        )
    }
}

