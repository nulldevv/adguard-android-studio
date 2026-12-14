package io.sentry.android.replay;

/** ModifierExtensions.kt */
public final class t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final io.sentry.android.replay.t$a e;

    static {
        io.sentry.android.replay.t$a item = new io.sentry.android.replay.t$a();
        e = item;
    }

    public t$a() {
        super(2);
    }

    public final String a(String text, String text2) {
        kotlin.jvm.internal.p.g((Object) text2, "<anonymous parameter 1>");
        return text;
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        String text2 = (String) object2;
        String text3 = this.a(text, text2);
        return text3;
    }
}
