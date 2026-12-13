package androidx.work.impl.utils;

import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.time.Duration;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.impl.utils.DurationApi26Impl, reason: use source file name */
/* JADX INFO: compiled from: DurationApi26.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
@Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001¨\u0006\u0003"}, m34209d2 = {"toMillisCompat", "", "Ljava/time/Duration;", "work-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class DurationApi26 {
    @DoNotInline
    public static final long toMillisCompat(Duration duration) {
        Intrinsics3.m34267g(duration, "<this>");
        return duration.toMillis();
    }
}
