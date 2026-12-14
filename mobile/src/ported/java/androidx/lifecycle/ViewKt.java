package androidx.lifecycle;

/** View.kt */
public final class ViewKt {
    private ViewKt() {}

    public static final androidx.lifecycle.LifecycleOwner findViewTreeLifecycleOwner(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        return androidx.lifecycle.ViewTreeLifecycleOwner.get(view);
    }
}
