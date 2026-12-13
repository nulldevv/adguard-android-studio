package io.sentry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.B, reason: use source file name */
/* JADX INFO: compiled from: FullyDisplayedReporter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FullyDisplayedReporter {

    /* JADX INFO: renamed from: b */
    public static final FullyDisplayedReporter f33918b = new FullyDisplayedReporter();

    /* JADX INFO: renamed from: a */
    public final List<a> f33919a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: io.sentry.B$a */
    /* JADX INFO: compiled from: FullyDisplayedReporter.java */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    public static FullyDisplayedReporter m30040a() {
        return f33918b;
    }

    /* JADX INFO: renamed from: b */
    public void m30041b(a aVar) {
        this.f33919a.add(aVar);
    }
}
