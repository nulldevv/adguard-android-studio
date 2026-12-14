package androidx.activity;

/** OnBackPressedDispatcher.kt */
public final class OnBackPressedDispatcherKt {
    private OnBackPressedDispatcherKt() {}

    public static final androidx.activity.OnBackPressedCallback addCallback(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.LifecycleOwner lifecycleOwner, boolean flag, kotlin.jvm.functions.Function1 onBackPressed) {
        kotlin.jvm.internal.p.f((Object) onBackPressedDispatcher, "<this>");
        kotlin.jvm.internal.p.f((Object) onBackPressed, "onBackPressed");
        androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1 item = new androidx.activity.OnBackPressedDispatcherKt$addCallback$callback$1(flag, onBackPressed);
        if (lifecycleOwner == null) {
            onBackPressedDispatcher.addCallback((androidx.activity.OnBackPressedCallback) item);
            return item;
        }
        onBackPressedDispatcher.addCallback(lifecycleOwner, (androidx.activity.OnBackPressedCallback) item);
        return item;
    }

    public static androidx.activity.OnBackPressedCallback addCallback$default(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.LifecycleOwner lifecycleOwner, boolean flag, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return androidx.activity.OnBackPressedDispatcherKt.addCallback(onBackPressedDispatcher, lifecycleOwner, flag, function1);
            }
            return androidx.activity.OnBackPressedDispatcherKt.addCallback(onBackPressedDispatcher, lifecycleOwner, true, function1);
        }
        int value4 = (value & 2);
        if (value4 == 0) {
            return androidx.activity.OnBackPressedDispatcherKt.addCallback(onBackPressedDispatcher, (androidx.lifecycle.LifecycleOwner) null, flag, function1);
        }
        return androidx.activity.OnBackPressedDispatcherKt.addCallback(onBackPressedDispatcher, (androidx.lifecycle.LifecycleOwner) null, true, function1);
    }
}
