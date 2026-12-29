package cz.nejakejtomas.kmp.utils.compose.snackbar

import android.content.Context
import androidx.annotation.StringRes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@IgnorableReturnValue
public fun SnackbarHostState<Unit>.show(
    coroutineScope: CoroutineScope,
    context: Context,
    @StringRes stringRes: Int
): Job = coroutineScope.launch {
    val _ = show(context.getString(stringRes))
}

@IgnorableReturnValue
public fun SnackbarHostState<Unit>.show(
    coroutineScope: CoroutineScope,
    context: Context,
    @StringRes stringRes: Int,
    vararg formatArgs: Any
): Job = coroutineScope.launch {
    val _ = show(context.getString(stringRes, *formatArgs))
}

@IgnorableReturnValue
context(coroutineScope: CoroutineScope, context: Context)
public fun SnackbarHostState<Unit>.show(@StringRes stringRes: Int): Job =
    show(coroutineScope, context, stringRes)

@IgnorableReturnValue
context(coroutineScope: CoroutineScope, context: Context)
public fun SnackbarHostState<Unit>.show(@StringRes stringRes: Int, vararg formatArgs: Any): Job =
    show(coroutineScope, context, stringRes, *formatArgs)

@IgnorableReturnValue
public fun <T> SnackbarHostState<T>.show(
    coroutineScope: CoroutineScope,
    context: Context,
    data: T,
    @StringRes stringRes: Int,
): Job = coroutineScope.launch {
    val _ = show(
        message = context.getString(stringRes),
        data = data,
    )
}

@IgnorableReturnValue
public fun <T> SnackbarHostState<T>.show(
    coroutineScope: CoroutineScope,
    context: Context,
    data: T,
    @StringRes stringRes: Int,
    vararg formatArgs: Any,
): Job = coroutineScope.launch {
    val _ = show(
        message = context.getString(stringRes, *formatArgs),
        data = data,
    )
}

@IgnorableReturnValue
context(coroutineScope: CoroutineScope, context: Context)
public fun <T> SnackbarHostState<T>.show(data: T, @StringRes stringRes: Int): Job =
    show(
        coroutineScope = coroutineScope,
        context = context,
        stringRes = stringRes,
        data = data,
    )

@IgnorableReturnValue
context(coroutineScope: CoroutineScope, context: Context)
public fun <T> SnackbarHostState<T>.show(
    data: T,
    @StringRes stringRes: Int,
    vararg formatArgs: Any,
): Job = show(
    coroutineScope = coroutineScope,
    context = context,
    stringRes = stringRes,
    formatArgs = formatArgs,
    data = data,
)