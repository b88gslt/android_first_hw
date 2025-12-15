package com.example.android_first_hm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.android_first_hm.data.QuizRepository
import com.example.android_first_hm.ui.*
import com.example.android_first_hm.ui.theme.Android_First_HMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_First_HMTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuizApp()
                }
            }
        }
    }
}

@Composable
fun QuizApp() {
    val questions = QuizRepository.questions
    
    var currentQuestionIndex by rememberSaveable { mutableStateOf(-1) }
    var selectedAnswerIndex by rememberSaveable { mutableStateOf<Int?>(null) }
    var correctAnswersCount by rememberSaveable { mutableStateOf(0) }
    var isQuizCompleted by rememberSaveable { mutableStateOf(false) }
    
    val stateHolder = remember {
        QuizStateHolder(
            getState = {
                QuizUiState(
                    currentQuestionIndex = currentQuestionIndex,
                    selectedAnswerIndex = selectedAnswerIndex,
                    correctAnswersCount = correctAnswersCount,
                    isQuizCompleted = isQuizCompleted,
                    questions = questions
                )
            },
            updateState = { newState ->
                currentQuestionIndex = newState.currentQuestionIndex
                selectedAnswerIndex = newState.selectedAnswerIndex
                correctAnswersCount = newState.correctAnswersCount
                isQuizCompleted = newState.isQuizCompleted
            }
        )
    }
    
    val uiState = QuizUiState(
        currentQuestionIndex = currentQuestionIndex,
        selectedAnswerIndex = selectedAnswerIndex,
        correctAnswersCount = correctAnswersCount,
        isQuizCompleted = isQuizCompleted,
        questions = questions
    )
    
    when {
        uiState.isQuizCompleted -> {
            val result = QuizResult.fromState(uiState)
            ResultScreen(
                result = result,
                onRestartClick = {
                    stateHolder.resetQuiz()
                }
            )
        }
        currentQuestionIndex >= 0 -> {
            val currentQuestion = uiState.currentQuestion
            if (currentQuestion != null) {
                QuestionScreen(
                    question = currentQuestion,
                    questionNumber = uiState.currentQuestionIndex + 1,
                    totalQuestions = uiState.totalQuestions,
                    selectedAnswerIndex = uiState.selectedAnswerIndex,
                    onAnswerSelected = { index ->
                        stateHolder.selectAnswer(index)
                    },
                    onNextClick = {
                        stateHolder.nextQuestion()
                    }
                )
            } else {
                WelcomeScreen(
                    onStartClick = {
                        stateHolder.startQuiz()
                    }
                )
            }
        }
        else -> {
            WelcomeScreen(
                onStartClick = {
                    stateHolder.startQuiz()
                }
            )
        }
    }
}