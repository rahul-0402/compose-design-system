# Components

Every image here is a Roborazzi golden from [`designsystem/src/test/screenshots`](../designsystem/src/test/screenshots).
CI fails when a component stops matching its golden, so these are what the code renders today, not what it
looked like when the page was written. Light theme on the left, dark on the right. Each also has a `_font150`
golden at 1.5x font scale in the same folder.

Wrap your UI in `AppTheme { }`. Components read colours, type, spacing and shapes from it, and Material 3
components inside it pick up the same tokens.

## Buttons

Four variants. While `loading`, the label is swapped for a spinner, clicks are ignored and the width stays the same. `Destructive` is for actions that delete something or can't be undone.

<img src="../designsystem/src/test/screenshots/button_variants_light.png" width="360" alt="button variants, light theme"> <img src="../designsystem/src/test/screenshots/button_variants_dark.png" width="360" alt="button variants, dark theme">

<img src="../designsystem/src/test/screenshots/button_states_light.png" width="360" alt="button states, light theme"> <img src="../designsystem/src/test/screenshots/button_states_dark.png" width="360" alt="button states, dark theme">

```kotlin
DsButton(text = "Save", onClick = ::save)
DsButton(text = "Delete", onClick = ::delete, variant = ButtonVariant.Destructive)
DsButton(text = "Saving", onClick = {}, loading = true)
```

## Text fields

Built on `TextFieldState`. Helper text, error and counter share one supporting line, and an error replaces the helper text. `maxLength` is a soft limit: text past it is kept and the field shows an error, so a paste isn't silently cut off.

<img src="../designsystem/src/test/screenshots/textfield_states_light.png" width="360" alt="textfield states, light theme"> <img src="../designsystem/src/test/screenshots/textfield_states_dark.png" width="360" alt="textfield states, dark theme">

```kotlin
DsTextField(
    state = rememberTextFieldState(),
    label = "Bio",
    helperText = "Shown on your profile",
    maxLength = 160,
)
```

## Cards and list items

`Outlined` is the default so lists of cards stay calm; `Elevated` is for the one card that should stand out. A list item reads as one item to TalkBack. Don't put a clickable list item inside a clickable card: the touch targets overlap.

<img src="../designsystem/src/test/screenshots/card_styles_light.png" width="360" alt="card styles, light theme"> <img src="../designsystem/src/test/screenshots/card_styles_dark.png" width="360" alt="card styles, dark theme">

<img src="../designsystem/src/test/screenshots/list_items_light.png" width="360" alt="list items, light theme"> <img src="../designsystem/src/test/screenshots/list_items_dark.png" width="360" alt="list items, dark theme">

```kotlin
DsCard(style = CardStyle.Elevated, onClick = ::openOrder) {
    Text("Order #1042", style = AppTheme.typography.titleMedium)
}
DsListItem(
    headline = "Notifications",
    supporting = "Sounds, badges, quiet hours",
    onClick = ::openNotifications,
)
```

## Chips, badges and avatars

Avatars fall back to initials when there's no image. Badges show at most 99+ but TalkBack reads the full number.

<img src="../designsystem/src/test/screenshots/chips_light.png" width="360" alt="chips, light theme"> <img src="../designsystem/src/test/screenshots/chips_dark.png" width="360" alt="chips, dark theme">

<img src="../designsystem/src/test/screenshots/badges_light.png" width="360" alt="badges, light theme"> <img src="../designsystem/src/test/screenshots/badges_dark.png" width="360" alt="badges, dark theme">

<img src="../designsystem/src/test/screenshots/avatars_light.png" width="360" alt="avatars, light theme"> <img src="../designsystem/src/test/screenshots/avatars_dark.png" width="360" alt="avatars, dark theme">

```kotlin
DsFilterChip(label = "Kotlin", selected = selected, onSelectedChange = { selected = it })
DsInputChip(label = "Compose", onRemove = { tags -= "Compose" })
DsBadge(count = 3)
DsAvatar(name = "Asha Rao", size = AvatarSize.Large)
```

## Top app bar and navigation bar

`scrolled` is a plain boolean: the screen already knows whether its list is scrolled, and the bar switches to its raised colour. Both bars apply their own window insets.

<img src="../designsystem/src/test/screenshots/top_app_bar_light.png" width="360" alt="top app bar, light theme"> <img src="../designsystem/src/test/screenshots/top_app_bar_dark.png" width="360" alt="top app bar, dark theme">

<img src="../designsystem/src/test/screenshots/navigation_bar_light.png" width="360" alt="navigation bar, light theme"> <img src="../designsystem/src/test/screenshots/navigation_bar_dark.png" width="360" alt="navigation bar, dark theme">

```kotlin
DsTopAppBar(
    title = "Settings",
    navigationIcon = { DsBackButton(onClick = onBack) },
    scrolled = listState.canScrollBackward,
)
DsNavigationBar {
    DsNavigationBarItem(selected = tab == Home, onClick = { tab = Home }, icon = homeIcon, label = "Home")
}
```

## Snackbars

`show()` suspends until the snackbar is dismissed or its action is tapped, and calls made in the meantime wait their turn. Timeouts get longer when the user has asked for more time in accessibility settings.

<img src="../designsystem/src/test/screenshots/snackbar_action_light.png" width="360" alt="snackbar action, light theme"> <img src="../designsystem/src/test/screenshots/snackbar_action_dark.png" width="360" alt="snackbar action, dark theme">

<img src="../designsystem/src/test/screenshots/snackbar_dismiss_light.png" width="360" alt="snackbar dismiss, light theme"> <img src="../designsystem/src/test/screenshots/snackbar_dismiss_dark.png" width="360" alt="snackbar dismiss, dark theme">

<img src="../designsystem/src/test/screenshots/snackbar_dismiss_long_light.png" width="360" alt="snackbar dismiss long, light theme"> <img src="../designsystem/src/test/screenshots/snackbar_dismiss_long_dark.png" width="360" alt="snackbar dismiss long, dark theme">

```kotlin
val snackbars = remember { DsSnackbarHostState() }
DsSnackbarHost(snackbars)

scope.launch {
    if (snackbars.show("Conversation archived", actionLabel = "Undo") == SnackbarResult.ActionPerformed) {
        unarchive()
    }
}
```

## Dialogs and bottom sheets

`destructive = true` styles the confirm button as a destructive action. The sheet opens fully expanded unless you pass `skipPartiallyExpanded = false`.

<img src="../designsystem/src/test/screenshots/dialog_light.png" width="240" alt="dialog, light theme"> <img src="../designsystem/src/test/screenshots/dialog_dark.png" width="240" alt="dialog, dark theme">

<img src="../designsystem/src/test/screenshots/bottom_sheet_light.png" width="240" alt="bottom sheet, light theme"> <img src="../designsystem/src/test/screenshots/bottom_sheet_dark.png" width="240" alt="bottom sheet, dark theme">

```kotlin
DsDialog(
    title = "Delete draft?",
    text = "This can't be undone.",
    confirmLabel = "Delete",
    onConfirm = ::delete,
    onDismissRequest = { showDialog = false },
    destructive = true,
)
```

## Empty, error and loading states

`DsLoadingState` waits `showAfterMillis` before it draws anything, so a fast load doesn't flash a spinner.

<img src="../designsystem/src/test/screenshots/state_empty_light.png" width="360" alt="state empty, light theme"> <img src="../designsystem/src/test/screenshots/state_empty_dark.png" width="360" alt="state empty, dark theme">

<img src="../designsystem/src/test/screenshots/state_error_light.png" width="360" alt="state error, light theme"> <img src="../designsystem/src/test/screenshots/state_error_dark.png" width="360" alt="state error, dark theme">

<img src="../designsystem/src/test/screenshots/state_loading_light.png" width="360" alt="state loading, light theme"> <img src="../designsystem/src/test/screenshots/state_loading_dark.png" width="360" alt="state loading, dark theme">

```kotlin
DsEmptyState(title = "No messages", message = "New messages show up here.")
DsErrorState(title = "Couldn't load", message = "Check your connection.", onRetry = ::reload)
DsLoadingState(message = "Loading orders")
```

## Skeletons

A skeleton group reads as one "Loading" node instead of a run of empty boxes. With animations off in system settings the blocks stay solid.

<img src="../designsystem/src/test/screenshots/skeleton_light.png" width="360" alt="skeleton, light theme"> <img src="../designsystem/src/test/screenshots/skeleton_dark.png" width="360" alt="skeleton, dark theme">

```kotlin
DsSkeletonGroup {
    Row {
        DsSkeleton(Modifier.size(40.dp), shape = CircleShape)
        DsSkeletonText(lines = 2)
    }
}
```
