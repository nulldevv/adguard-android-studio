package androidx.activity;

/** OnBackPressedDispatcher.kt */
final class OnBackPressedDispatcher$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.activity.OnBackPressedDispatcher this$0;

    public OnBackPressedDispatcher$2(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher) {
        super(1);
        this.this$0 = onBackPressedDispatcher;
    }

    public Object invoke(Object object) {
        androidx.activity.BackEventCompat backEventCompat = (androidx.activity.BackEventCompat) object;
        this.invoke(backEventCompat);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(androidx.activity.BackEventCompat backEvent) {
        kotlin.jvm.internal.p.g((Object) backEvent, "backEvent");
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
        androidx.activity.OnBackPressedDispatcher.access$onBackProgressed(onBackPressedDispatcher, backEvent);
    }
}
