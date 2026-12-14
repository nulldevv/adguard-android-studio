package androidx.navigation;

/** Activity.kt */
public final class ActivityKt {
    private ActivityKt() {}

    public static final androidx.navigation.NavController findNavController(android.app.Activity activity, int value) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        return androidx.navigation.Navigation.findNavController(activity, value);
    }
}
