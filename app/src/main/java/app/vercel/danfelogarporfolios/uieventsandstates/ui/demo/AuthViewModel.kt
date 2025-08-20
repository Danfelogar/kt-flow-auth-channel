package app.vercel.danfelogarporfolios.uieventsandstates.ui.demo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthScreenState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)

sealed class UiEvent {
    data object Idle: UiEvent()
    sealed class Input {
        data class EnterUsername(val username: String) : UiEvent()
        data class EnterPassword(val password: String) : UiEvent()
    }
    sealed class ButtonClick : UiEvent() {
        data object SignIn : UiEvent()
    }
    sealed class Navigation  {
        data object Home: UiEvent()
    }
    data class ShowSnackBar(val message: String) : UiEvent()
}

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {
    private var _state = MutableStateFlow(AuthScreenState())
    val state: StateFlow<AuthScreenState> = _state.stateIn(
        // Defines the coroutine scope for the state flow collection
        scope = viewModelScope,
        // Configures the flow to stay active while there are subscribers, with a 5-second timeout
        started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5000),
        // Provides the initial value for the state flow
        initialValue = AuthScreenState()
    )

    // Channel for one-time events that should be consumed only once (like navigation, snackbars)
    private val _event: Channel<UiEvent> = Channel()

    // Converts the channel to a flow for collection in the UI
    val event = _event.receiveAsFlow()

    fun signIn() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(2000)
            _state.update { it.copy(isLoading = false) }

            if(_state.value.username == "test" && _state.value.password == "123"){
                _event.send(UiEvent.Navigation.Home)
            }else {
                _event.send(UiEvent.ShowSnackBar("Invalid credentials"))
            }
        }
    }

    fun onEvent(event: UiEvent) {
        when (event) {
            is UiEvent.Input.EnterUsername -> {
                _state.update { it.copy(username = event.username) }
            }
            is UiEvent.Input.EnterPassword -> {
                _state.update { it.copy(password = event.password) }
            }
            is UiEvent.ButtonClick.SignIn -> {
                signIn()
            }
            else -> {}
        }
    }

}
