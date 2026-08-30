package com.example.ui

import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.PoemDatabase
import com.example.data.db.PoemEntity
import com.example.data.db.PoemRepository
import com.example.data.poet.InspirationPrompt
import com.example.data.poet.PoeticInspirations
import com.example.data.poet.PoeticStyles
import com.example.data.poet.PoetService
import com.example.ui.theme.CardPalettes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

data class PoetUiState(
    val inputThought: String = "",
    val selectedStyle: String = "Melancholic & Reflective",
    val selectedCardTheme: String = "Mulberry Muse",
    val isTransmuting: Boolean = false,
    val currentPoem: PoemEntity? = null,
    val isSpeaking: Boolean = false,
    val selectedTab: Int = 0, // 0 = Create, 1 = Keepsakes, 2 = Chronicle
    val searchQuery: String = "",
    val errorMessage: String? = null
)

class PoetViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PoemRepository
    private val poetService = PoetService()

    private var tts: TextToSpeech? = null
    private var isTtsReady = false

    private val _uiState = MutableStateFlow(PoetUiState())
    val uiState: StateFlow<PoetUiState> = _uiState.asStateFlow()

    init {
        val db = PoemDatabase.getInstance(application)
        repository = PoemRepository(db.poemDao())

        // Initial default poem with Bold Typography aesthetics
        val defaultPoem = PoemEntity(
            originalInput = "I missed the rain today.",
            poeticProse = "The clouds wept for a world that forgot to look up, and I, in my shelter, mourned the silver cadence of a sky I chose to ignore.",
            moodStyle = "Melancholic & Reflective",
            cardTheme = "Mulberry Muse",
            isFavorite = true
        )
        _uiState.value = _uiState.value.copy(
            currentPoem = defaultPoem,
            inputThought = "I missed the rain today."
        )

        // Seed initial favorite poem into database if empty
        viewModelScope.launch {
            repository.insertPoem(defaultPoem)
        }

        // Initialize Text-To-Speech
        tts = TextToSpeech(application) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.getDefault()
                tts?.setSpeechRate(0.88f) // Slower, poetic tempo
                tts?.setPitch(0.95f)
                isTtsReady = true
            }
        }
    }

    val allPoems: StateFlow<List<PoemEntity>> = combine(
        repository.allPoems,
        _uiState
    ) { poems, state ->
        if (state.searchQuery.isBlank()) {
            poems
        } else {
            val q = state.searchQuery.lowercase(Locale.ROOT)
            poems.filter {
                it.originalInput.lowercase(Locale.ROOT).contains(q) ||
                it.poeticProse.lowercase(Locale.ROOT).contains(q) ||
                it.moodStyle.lowercase(Locale.ROOT).contains(q)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val favoritePoems: StateFlow<List<PoemEntity>> = combine(
        repository.favoritePoems,
        _uiState
    ) { poems, state ->
        if (state.searchQuery.isBlank()) {
            poems
        } else {
            val q = state.searchQuery.lowercase(Locale.ROOT)
            poems.filter {
                it.originalInput.lowercase(Locale.ROOT).contains(q) ||
                it.poeticProse.lowercase(Locale.ROOT).contains(q) ||
                it.moodStyle.lowercase(Locale.ROOT).contains(q)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onInputChanged(newInput: String) {
        _uiState.value = _uiState.value.copy(inputThought = newInput, errorMessage = null)
    }

    fun onStyleSelected(style: String) {
        _uiState.value = _uiState.value.copy(selectedStyle = style)
    }

    fun onCardThemeSelected(theme: String) {
        _uiState.value = _uiState.value.copy(selectedCardTheme = theme)
        val current = _uiState.value.currentPoem
        if (current != null && current.id != 0L) {
            viewModelScope.launch {
                repository.updateCardTheme(current.id, theme)
                _uiState.value = _uiState.value.copy(
                    currentPoem = current.copy(cardTheme = theme)
                )
            }
        } else if (current != null) {
            _uiState.value = _uiState.value.copy(
                currentPoem = current.copy(cardTheme = theme)
            )
        }
    }

    fun onTabSelected(tabIndex: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = tabIndex)
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun selectInspiration(prompt: InspirationPrompt) {
        _uiState.value = _uiState.value.copy(
            inputThought = prompt.thought,
            selectedStyle = prompt.mood
        )
        transmuteThought()
    }

    fun selectEmotion(emotion: String) {
        _uiState.value = _uiState.value.copy(
            inputThought = emotion
        )
        transmuteThought()
    }

    fun feelingLucky() {
        val randomSpark = PoeticInspirations.getRandomLuckySpark()
        val randomTheme = CardPalettes.allStyles.random().name
        _uiState.value = _uiState.value.copy(
            inputThought = randomSpark.thought,
            selectedStyle = randomSpark.mood,
            selectedCardTheme = randomTheme,
            selectedTab = 0
        )
        transmuteThought()
    }

    fun transmuteThought() {
        val thought = _uiState.value.inputThought.trim()
        if (thought.isBlank()) {
            _uiState.value = _uiState.value.copy(errorMessage = "Please enter a word, thought, or emotion to elevate.")
            return
        }

        stopTts()
        _uiState.value = _uiState.value.copy(isTransmuting = true, errorMessage = null)

        viewModelScope.launch {
            val style = _uiState.value.selectedStyle
            val result = poetService.transfigureThought(thought, style)

            val prose = result.getOrElse {
                "In the quiet corridors of the mind, every thought holds an unwritten verse waiting for the light."
            }

            val newEntity = PoemEntity(
                originalInput = thought,
                poeticProse = prose,
                moodStyle = style,
                cardTheme = _uiState.value.selectedCardTheme,
                isFavorite = false,
                timestamp = System.currentTimeMillis()
            )

            val savedId = repository.insertPoem(newEntity)
            val entityWithId = newEntity.copy(id = savedId)

            _uiState.value = _uiState.value.copy(
                isTransmuting = false,
                currentPoem = entityWithId
            )
        }
    }

    fun toggleFavoriteCurrent() {
        val current = _uiState.value.currentPoem ?: return
        val newFav = !current.isFavorite
        viewModelScope.launch {
            if (current.id != 0L) {
                repository.toggleFavorite(current.id, current.isFavorite)
            }
            _uiState.value = _uiState.value.copy(
                currentPoem = current.copy(isFavorite = newFav)
            )
        }
    }

    fun toggleFavoritePoem(poem: PoemEntity) {
        viewModelScope.launch {
            repository.toggleFavorite(poem.id, poem.isFavorite)
            if (_uiState.value.currentPoem?.id == poem.id) {
                _uiState.value = _uiState.value.copy(
                    currentPoem = _uiState.value.currentPoem?.copy(isFavorite = !poem.isFavorite)
                )
            }
        }
    }

    fun deletePoem(poemId: Long) {
        viewModelScope.launch {
            repository.deletePoemById(poemId)
            if (_uiState.value.currentPoem?.id == poemId) {
                _uiState.value = _uiState.value.copy(currentPoem = null)
            }
        }
    }

    fun copyToClipboard(context: Context, text: String, label: String = "Poetic Verse") {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "Poetic verse copied to clipboard", Toast.LENGTH_SHORT).show()
    }

    fun sharePoem(context: Context, poem: PoemEntity) {
        val shareText = buildString {
            append("✨ \"${poem.poeticProse}\"\n\n")
            append("— Inspired by: \"${poem.originalInput}\"\n")
            append("🖋️ Written with Poet")
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        val chooser = Intent.createChooser(intent, "Share Poetic Prose")
        chooser.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        context.startActivity(chooser)
    }

    fun readAloud(text: String, context: Context) {
        if (!isTtsReady || tts == null) {
            Toast.makeText(context, "Voice engine initializing...", Toast.LENGTH_SHORT).show()
            return
        }

        if (_uiState.value.isSpeaking) {
            stopTts()
            return
        }

        _uiState.value = _uiState.value.copy(isSpeaking = true)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "PoemReading")

        // Auto reset speaking state after estimated duration
        val wordCount = text.split("\\s+".toRegex()).size
        val durationMs = (wordCount * 450L).coerceAtLeast(3000L)
        viewModelScope.launch {
            kotlinx.coroutines.delay(durationMs)
            if (_uiState.value.isSpeaking) {
                _uiState.value = _uiState.value.copy(isSpeaking = false)
            }
        }
    }

    fun stopTts() {
        tts?.stop()
        _uiState.value = _uiState.value.copy(isSpeaking = false)
    }

    fun setCurrentPoem(poem: PoemEntity) {
        _uiState.value = _uiState.value.copy(
            currentPoem = poem,
            inputThought = poem.originalInput,
            selectedStyle = poem.moodStyle,
            selectedCardTheme = poem.cardTheme,
            selectedTab = 0 // Switch back to editor
        )
    }

    override fun onCleared() {
        super.onCleared()
        tts?.stop()
        tts?.shutdown()
    }
}
