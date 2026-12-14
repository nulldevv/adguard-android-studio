package S1;

/** ThemeSymbiote.kt */
public final class g {
    private g() {}

    public static final void a(android.content.Context context, int value) {
        kotlin.jvm.internal.p.f((Object) context, "<this>");
        android.content.Context context2 = B2.a.a(context);
        if (context2 == null) {
            return;
        }
        context2.setTheme(value);
    }
}
