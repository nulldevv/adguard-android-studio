package androidx.work.impl.utils;

/** DurationApi26.kt */
public final class DurationApi26Impl {
    private DurationApi26Impl() {}

    public static final long toMillisCompat(java.time.Duration duration) {
        kotlin.jvm.internal.p.f((Object) duration, "<this>");
        return duration.toMillis();
    }
}
