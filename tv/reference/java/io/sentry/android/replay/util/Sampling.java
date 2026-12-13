package io.sentry.android.replay.util;

import io.sentry.util.Random3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.m, reason: use source file name */
/* JADX INFO: compiled from: Sampling.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lio/sentry/util/s;", "", "rate", "", "a", "(Lio/sentry/util/s;Ljava/lang/Double;)Z", "sentry-android-replay_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Sampling {
    /* JADX INFO: renamed from: a */
    public static final boolean m17263a(Random3 random3, Double d9) {
        Intrinsics.m19859f(random3, "<this>");
        return d9 != null && d9.doubleValue() >= random3.m18583c();
    }
}
