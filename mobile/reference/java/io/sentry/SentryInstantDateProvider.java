package io.sentry;

/* JADX INFO: renamed from: io.sentry.e2, reason: use source file name */
/* JADX INFO: compiled from: SentryInstantDateProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryInstantDateProvider implements SentryDateProvider {
    @Override // io.sentry.SentryDateProvider
    public SentryDate now() {
        return new SentryInstantDate();
    }
}
