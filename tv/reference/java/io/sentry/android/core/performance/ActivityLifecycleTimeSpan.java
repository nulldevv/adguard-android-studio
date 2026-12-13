package io.sentry.android.core.performance;

/* JADX INFO: renamed from: io.sentry.android.core.performance.b, reason: use source file name */
/* JADX INFO: compiled from: ActivityLifecycleTimeSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityLifecycleTimeSpan implements Comparable<ActivityLifecycleTimeSpan> {

    /* JADX INFO: renamed from: e */
    public final TimeSpan f14797e = new TimeSpan();

    /* JADX INFO: renamed from: i */
    public final TimeSpan f14798i = new TimeSpan();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(ActivityLifecycleTimeSpan activityLifecycleTimeSpan) {
        int iCompare = Long.compare(this.f14797e.m16912n(), activityLifecycleTimeSpan.f14797e.m16912n());
        return iCompare == 0 ? Long.compare(this.f14798i.m16912n(), activityLifecycleTimeSpan.f14798i.m16912n()) : iCompare;
    }

    /* JADX INFO: renamed from: e */
    public final TimeSpan m16879e() {
        return this.f14797e;
    }

    /* JADX INFO: renamed from: f */
    public final TimeSpan m16880f() {
        return this.f14798i;
    }
}
