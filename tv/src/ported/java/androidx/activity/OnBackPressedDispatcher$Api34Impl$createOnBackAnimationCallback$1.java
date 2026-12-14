package androidx.activity;

/** OnBackPressedDispatcher.kt */
public final class OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1 implements android.window.OnBackAnimationCallback {
    final B6.a $onBackCancelled;
    final B6.a $onBackInvoked;
    final kotlin.jvm.functions.Function1 $onBackProgressed;
    final kotlin.jvm.functions.Function1 $onBackStarted;

    public OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, B6.a item, B6.a item2) {
        this.$onBackStarted = function1;
        this.$onBackProgressed = function12;
        this.$onBackInvoked = item;
        this.$onBackCancelled = item2;
    }

    public void onBackCancelled() {
        B6.a item = this.$onBackCancelled;
        item.invoke();
    }

    public void onBackInvoked() {
        B6.a item = this.$onBackInvoked;
        item.invoke();
    }

    public void onBackProgressed(android.window.BackEvent backEvent) {
        kotlin.jvm.internal.p.f((Object) backEvent, "backEvent");
        kotlin.jvm.functions.Function1 function1 = this.$onBackProgressed;
        androidx.activity.BackEventCompat backEventCompat = new androidx.activity.BackEventCompat(backEvent);
        function1.invoke((Object) backEventCompat);
    }

    public void onBackStarted(android.window.BackEvent backEvent) {
        kotlin.jvm.internal.p.f((Object) backEvent, "backEvent");
        kotlin.jvm.functions.Function1 function1 = this.$onBackStarted;
        androidx.activity.BackEventCompat backEventCompat = new androidx.activity.BackEventCompat(backEvent);
        function1.invoke((Object) backEventCompat);
    }
}
