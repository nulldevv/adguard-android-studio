package io.sentry;

/* JADX INFO: renamed from: io.sentry.g0, reason: use source file name */
/* JADX INFO: compiled from: JavaMemoryCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JavaMemoryCollector implements IPerformanceSnapshotCollector {

    /* JADX INFO: renamed from: a */
    public final Runtime f15440a = Runtime.getRuntime();

    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: c */
    public void mo16197c(PerformanceCollectionData performanceCollectionData) {
        performanceCollectionData.m16173b(new MemoryCollectionData(System.currentTimeMillis(), this.f15440a.totalMemory() - this.f15440a.freeMemory()));
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: e */
    public void mo16198e() {
    }
}
