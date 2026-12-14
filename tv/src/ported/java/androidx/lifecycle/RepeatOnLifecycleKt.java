package androidx.lifecycle;

/** RepeatOnLifecycle.kt */
public final class RepeatOnLifecycleKt {
    private RepeatOnLifecycleKt() {}

    public static final Object repeatOnLifecycle(androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.Lifecycle$State state, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.INITIALIZED;
        if (state == state2) {
            String text = "repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        androidx.lifecycle.Lifecycle$State state3 = lifecycle.getCurrentState();
        androidx.lifecycle.Lifecycle$State state4 = androidx.lifecycle.Lifecycle$State.DESTROYED;
        if (state3 != state4) {
            androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3 item2 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, state, function2, (r6.d) null);
            Object object = X7.H.b((kotlin.jvm.functions.Function2) item2, item);
            Object object2 = s6.b.d();
            if (object != object2) {
                m6.E item3 = m6.E.a;
                return item3;
            }
            return object;
        }
        m6.E item4 = m6.E.a;
        return item4;
    }

    public static final Object repeatOnLifecycle(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$State state, kotlin.jvm.functions.Function2 function2, r6.d item) {
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Object object = androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, function2, item);
        Object object2 = s6.b.d();
        if (object != object2) {
            m6.E item2 = m6.E.a;
            return item2;
        }
        return object;
    }
}
