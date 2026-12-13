package io.sentry;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.E2, reason: use source file name */
/* JADX INFO: compiled from: SentryValues.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryValues<T> {

    /* JADX INFO: renamed from: a */
    public final List<T> f14119a;

    public SentryValues(List<T> list) {
        this.f14119a = new ArrayList(list == null ? new ArrayList<>(0) : list);
    }

    /* JADX INFO: renamed from: a */
    public List<T> m15962a() {
        return this.f14119a;
    }
}
