package io.sentry;

/* JADX INFO: renamed from: io.sentry.g0, reason: use source file name */
/* JADX INFO: compiled from: JavaMemoryCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaMemoryCollector implements IPerformanceSnapshotCollector {

    /* JADX INFO: renamed from: a */
    public final Runtime f35292a = Runtime.getRuntime();

    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: c */
    public void mo30377c(PerformanceCollectionData performanceCollectionData) {
        performanceCollectionData.m30353b(new MemoryCollectionData(System.currentTimeMillis(), this.f35292a.totalMemory() - this.f35292a.freeMemory()));
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    /* JADX INFO: renamed from: e */
    public void mo30378e() {
    }
}
