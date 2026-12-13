package io.sentry.android.core;

import io.sentry.SentryDate;
import io.sentry.SentryDateProvider;
import io.sentry.SentryNanotimeDateProvider;

/* JADX INFO: renamed from: io.sentry.android.core.u0, reason: use source file name */
/* JADX INFO: compiled from: SentryAndroidDateProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryAndroidDateProvider implements SentryDateProvider {

    /* JADX INFO: renamed from: a */
    public SentryDateProvider f34699a = new SentryNanotimeDateProvider();

    @Override // io.sentry.SentryDateProvider
    public SentryDate now() {
        return this.f34699a.now();
    }
}
