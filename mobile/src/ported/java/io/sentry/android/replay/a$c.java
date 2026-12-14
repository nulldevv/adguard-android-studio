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

    public final CharSequence a(N8.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.getValue();
        char value = N8.o.k1((CharSequence) text);
        String text2 = String.valueOf(value);
        kotlin.jvm.internal.p.e((Object) text2, "null cannot be cast to non-null type java.lang.String");
        java.util.Locale locale = java.util.Locale.ROOT;
        String text3 = text2.toUpperCase(locale);
        kotlin.jvm.internal.p.f((Object) text3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return text3;
    }

    public Object invoke(Object object) {
        N8.i item = (N8.i) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
