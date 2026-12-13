package io.sentry;

/* JADX INFO: renamed from: io.sentry.l2, reason: use source file name */
/* JADX INFO: compiled from: SentryNanotimeDateProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryNanotimeDateProvider implements SentryDateProvider {
    @Override // io.sentry.SentryDateProvider
    public SentryDate now() {
        return new SentryNanotimeDate();
    }
}
