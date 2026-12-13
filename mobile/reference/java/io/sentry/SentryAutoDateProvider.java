package io.sentry;

import io.sentry.util.Platform;

/* JADX INFO: renamed from: io.sentry.t1, reason: use source file name */
/* JADX INFO: compiled from: SentryAutoDateProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryAutoDateProvider implements SentryDateProvider {

    /* JADX INFO: renamed from: a */
    public final SentryDateProvider f35789a;

    public SentryAutoDateProvider() {
        if (m32552a()) {
            this.f35789a = new SentryInstantDateProvider();
        } else {
            this.f35789a = new SentryNanotimeDateProvider();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32552a() {
        return Platform.m32759c() && Platform.m32758b();
    }

    @Override // io.sentry.SentryDateProvider
    public SentryDate now() {
        return this.f35789a.now();
    }
}
