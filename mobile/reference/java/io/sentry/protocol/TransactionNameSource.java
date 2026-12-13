package io.sentry.protocol;

import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.protocol.A, reason: use source file name */
/* JADX INFO: compiled from: TransactionNameSource.java */
/* JADX INFO: loaded from: classes3.dex */
public enum TransactionNameSource {
    CUSTOM,
    URL,
    ROUTE,
    VIEW,
    COMPONENT,
    TASK;

    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }
}
