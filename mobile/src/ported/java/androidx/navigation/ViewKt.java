package androidx.navigation;

/** View.kt */
public final class ViewKt {
    private ViewKt() {}

    public static final androidx.navigation.NavController findNavController(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        return androidx.navigation.Navigation.findNavController(view);
    }
}
