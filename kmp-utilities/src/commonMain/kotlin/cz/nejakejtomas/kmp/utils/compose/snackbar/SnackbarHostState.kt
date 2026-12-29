package cz.nejakejtomas.kmp.utils.compose.snackbar

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult

public class SnackbarHostState<T> {
    internal val materialSnackbarHostState = SnackbarHostState()

    internal suspend fun show(snackbarVisuals: SnackbarVisuals<T>): SnackbarResult {
        return materialSnackbarHostState.showSnackbar(snackbarVisuals)
    }

    public suspend fun show(
        message: String,
        actionLabel: String? = null,
        withDismissAction: Boolean = false,
        duration: SnackbarDuration =
            if (actionLabel == null) SnackbarDuration.Short else SnackbarDuration.Indefinite,
        colors: SnackbarColors = SnackbarDefaults.snackbarColors(),
        data: T,
    ): SnackbarResult {
        return show(
            SnackbarVisuals(
                message = message,
                actionLabel = actionLabel,
                withDismissAction = withDismissAction,
                duration = duration,
                colors = colors,
                data = data,
            )
        )
    }
}

public suspend fun cz.nejakejtomas.kmp.utils.compose.snackbar.SnackbarHostState<Unit>.show(
    message: String,
    actionLabel: String? = null,
    withDismissAction: Boolean = false,
    duration: SnackbarDuration =
        if (actionLabel == null) SnackbarDuration.Short else SnackbarDuration.Indefinite,
    colors: SnackbarColors = SnackbarDefaults.snackbarColors(),
): SnackbarResult = show(
    message = message,
    actionLabel = actionLabel,
    withDismissAction = withDismissAction,
    duration = duration,
    colors = colors,
    data = Unit
)