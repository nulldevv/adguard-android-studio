package io.sentry.android.core;

import android.os.Debug;
import io.sentry.IPerformanceSnapshotCollector;
import io.sentry.MemoryCollectionData;
import io.sentry.PerformanceCollectionData;

/* JADX INFO: renamed from: io.sentry.android.core.v, reason: use source file name */
/* JADX INFO: compiled from: AndroidMemoryCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public class AndroidMemoryCollector implements IPerformanceSnapshotCollector {
    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: c */
    public void mo16197c(PerformanceCollectionData performanceCollectionData) {
        performanceCollectionData.m16173b(new MemoryCollectionData(System.currentTimeMillis(), Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(), Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize()));
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: e */
    public void mo16198e() {
    }
}
