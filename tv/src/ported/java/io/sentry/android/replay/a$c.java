package io.sentry.android.replay;

/** DefaultReplayBreadcrumbConverter.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final io.sentry.android.replay.a$c e;

    static {
        io.sentry.android.replay.a$c item = new io.sentry.android.replay.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final CharSequence a(V7.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        String text = it.getValue();
        char value = V7.o.j1((CharSequence) text);
        String text2 = String.valueOf(value);
        kotlin.jvm.internal.p.d((Object) text2, "null cannot be cast to non-null type java.lang.String");
        java.util.Locale locale = java.util.Locale.ROOT;
        String text3 = text2.toUpperCase(locale);
        kotlin.jvm.internal.p.e((Object) text3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return text3;
    }

    public Object invoke(Object object) {
        V7.i item = (V7.i) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
