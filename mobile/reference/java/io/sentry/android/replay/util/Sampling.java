package io.sentry.android.replay.util;

import io.sentry.util.Random;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.m, reason: use source file name */
/* JADX INFO: compiled from: Sampling.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lio/sentry/util/s;", "", "rate", "", "a", "(Lio/sentry/util/s;Ljava/lang/Double;)Z", "sentry-android-replay_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Sampling {
    /* JADX INFO: renamed from: a */
    public static final boolean m31443a(Random random, Double d10) {
        Intrinsics3.m34267g(random, "<this>");
        return d10 != null && d10.doubleValue() >= random.m32763c();
    }
}
