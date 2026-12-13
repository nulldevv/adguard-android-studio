package io.sentry;

import io.sentry.util.Platform;

/* JADX INFO: renamed from: io.sentry.t1, reason: use source file name */
/* JADX INFO: compiled from: SentryAutoDateProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryAutoDateProvider implements SentryDateProvider {

    /* JADX INFO: renamed from: a */
    public final SentryDateProvider f15937a;

    public SentryAutoDateProvider() {
        if (m18372a()) {
            this.f15937a = new SentryInstantDateProvider();
        } else {
            this.f15937a = new SentryNanotimeDateProvider();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18372a() {
        return Platform.m18579c() && Platform.m18578b();
    }

    @Override // io.sentry.SentryDateProvider
    public SentryDate now() {
        return this.f15937a.now();
    }
}
