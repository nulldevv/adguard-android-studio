package p429s;

import io.sentry.Sentry;
import p472w2.SentryApi;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s.g, reason: use source file name */
/* JADX INFO: compiled from: SentryApiImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lw2/e;", "", "throwable", "Lm6/E;", "a", "(Lw2/e;Ljava/lang/Throwable;)V", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class SentryApiImpl2 {
    /* JADX INFO: renamed from: a */
    public static final void m23846a(SentryApi sentryApi, Throwable throwable) {
        Intrinsics.m19859f(sentryApi, "<this>");
        Intrinsics.m19859f(throwable, "throwable");
        if (sentryApi.isEnabled()) {
            Sentry.m18155i(throwable);
        }
    }
}
