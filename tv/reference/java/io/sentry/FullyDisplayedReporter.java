package io.sentry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.B, reason: use source file name */
/* JADX INFO: compiled from: FullyDisplayedReporter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FullyDisplayedReporter {

    /* JADX INFO: renamed from: b */
    public static final FullyDisplayedReporter f14066b = new FullyDisplayedReporter();

    /* JADX INFO: renamed from: a */
    public final List<a> f14067a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: io.sentry.B$a */
    /* JADX INFO: compiled from: FullyDisplayedReporter.java */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    public static FullyDisplayedReporter m15860a() {
        return f14066b;
    }

    /* JADX INFO: renamed from: b */
    public void m15861b(a aVar) {
        this.f14067a.add(aVar);
    }
}
