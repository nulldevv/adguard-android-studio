package io.sentry;

/* JADX INFO: renamed from: io.sentry.S0, reason: use source file name */
/* JADX INFO: compiled from: PerformanceCollectionData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PerformanceCollectionData {

    /* JADX INFO: renamed from: a */
    public MemoryCollectionData f14234a = null;

    /* JADX INFO: renamed from: b */
    public CpuCollectionData f14235b = null;

    /* JADX INFO: renamed from: a */
    public void m16172a(CpuCollectionData cpuCollectionData) {
        if (cpuCollectionData != null) {
            this.f14235b = cpuCollectionData;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16173b(MemoryCollectionData memoryCollectionData) {
        if (memoryCollectionData != null) {
            this.f14234a = memoryCollectionData;
        }
    }

    /* JADX INFO: renamed from: c */
    public CpuCollectionData m16174c() {
        return this.f14235b;
    }

    /* JADX INFO: renamed from: d */
    public MemoryCollectionData m16175d() {
        return this.f14234a;
    }
}
