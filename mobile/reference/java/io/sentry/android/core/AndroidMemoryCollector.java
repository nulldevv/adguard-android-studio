package io.sentry.android.core;

import android.os.Debug;
import io.sentry.IPerformanceSnapshotCollector;
import io.sentry.MemoryCollectionData;
import io.sentry.PerformanceCollectionData;

/* JADX INFO: renamed from: io.sentry.android.core.v, reason: use source file name */
/* JADX INFO: compiled from: AndroidMemoryCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public class AndroidMemoryCollector implements IPerformanceSnapshotCollector {
    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: c */
    public void mo30377c(PerformanceCollectionData performanceCollectionData) {
        performanceCollectionData.m30353b(new MemoryCollectionData(System.currentTimeMillis(), Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(), Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize()));
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: e */
    public void mo30378e() {
    }
}
