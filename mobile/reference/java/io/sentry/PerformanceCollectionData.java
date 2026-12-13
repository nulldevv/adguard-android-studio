package io.sentry;

/* JADX INFO: renamed from: io.sentry.S0, reason: use source file name */
/* JADX INFO: compiled from: PerformanceCollectionData.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PerformanceCollectionData {

    /* JADX INFO: renamed from: a */
    public MemoryCollectionData f34086a = null;

    /* JADX INFO: renamed from: b */
    public CpuCollectionData f34087b = null;

    /* JADX INFO: renamed from: a */
    public void m30352a(CpuCollectionData cpuCollectionData) {
        if (cpuCollectionData != null) {
            this.f34087b = cpuCollectionData;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m30353b(MemoryCollectionData memoryCollectionData) {
        if (memoryCollectionData != null) {
            this.f34086a = memoryCollectionData;
        }
    }

    /* JADX INFO: renamed from: c */
    public CpuCollectionData m30354c() {
        return this.f34087b;
    }

    /* JADX INFO: renamed from: d */
    public MemoryCollectionData m30355d() {
        return this.f34086a;
    }
}
