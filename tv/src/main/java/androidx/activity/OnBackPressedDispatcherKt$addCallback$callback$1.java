package androidx.activity;

import kotlin.jvm.functions.Function1;

/** OnBackPressedDispatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"},
    d2 = {"androidx/activity/OnBackPressedDispatcherKt$addCallback$callback$1", "Landroidx/activity/OnBackPressedCallback;", "Lm6/E;", "handleOnBackPressed", "()V", "activity_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class OnBackPressedDispatcherKt$addCallback$callback$1 extends OnBackPressedCallback {
    final Function1 $onBackPressed;

    public OnBackPressedDispatcherKt$addCallback$callback$1(boolean flag, Function1 action) {
        super(flag);
        this.$onBackPressed = action;
    }

    public void handleOnBackPressed() {
        this.$onBackPressed.invoke(this);
    }
}
