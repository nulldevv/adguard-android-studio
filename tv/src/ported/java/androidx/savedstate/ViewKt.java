package androidx.savedstate;

/** View.kt */
public final class ViewKt {
    private ViewKt() {}

    public static final androidx.savedstate.SavedStateRegistryOwner findViewTreeSavedStateRegistryOwner(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        return androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(view);
    }
}
