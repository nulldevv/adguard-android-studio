package p491u;

import io.sentry.Sentry;
import p484t3.SentryApi;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u.g, reason: use source file name */
/* JADX INFO: compiled from: SentryApiImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lt3/e;", "", "throwable", "Le7/E;", "a", "(Lt3/e;Ljava/lang/Throwable;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SentryApiImpl2 {
    /* JADX INFO: renamed from: a */
    public static final void m38255a(SentryApi sentryApi, Throwable throwable) {
        Intrinsics3.m34267g(sentryApi, "<this>");
        Intrinsics3.m34267g(throwable, "throwable");
        if (sentryApi.isEnabled()) {
            Sentry.m32335i(throwable);
        }
    }
}
