package io.sentry.android.replay;

/** ReplayCache.kt */
public final class h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final io.sentry.android.replay.h$c e;

    static {
        io.sentry.android.replay.h$c item = new io.sentry.android.replay.h$c();
        e = item;
    }

    public h$c() {
        super(1);
    }

    public final CharSequence a(java.util.Map.Entry entry) {
        kotlin.jvm.internal.p.f((Object) entry, "<name for destructuring parameter 0>");
        Object object = entry.getKey();
        String text = (String) object;
        Object object2 = entry.getValue();
        String text2 = (String) object2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append((char) 61);
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        return text3;
    }

    public Object invoke(Object object) {
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        CharSequence charSequence = this.a(entry);
        return charSequence;
    }
}
