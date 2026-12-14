package io.sentry.android.replay.util;

/** Context.kt */
public final class c {
    private c() {}

    public static final android.content.Context a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "<this>");
        android.content.Context context2 = context.getApplicationContext();
        if (context2 != null) {
            return context2;
        }
        return context;
    }
}
