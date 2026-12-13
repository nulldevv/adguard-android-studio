package io.sentry;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.E2, reason: use source file name */
/* JADX INFO: compiled from: SentryValues.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryValues<T> {

    /* JADX INFO: renamed from: a */
    public final List<T> f33971a;

    public SentryValues(List<T> list) {
        this.f33971a = new ArrayList(list == null ? new ArrayList<>(0) : list);
    }

    /* JADX INFO: renamed from: a */
    public List<T> m30142a() {
        return this.f33971a;
    }
}
