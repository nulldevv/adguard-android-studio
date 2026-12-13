package io.sentry.android.core.performance;

/* JADX INFO: renamed from: io.sentry.android.core.performance.b, reason: use source file name */
/* JADX INFO: compiled from: ActivityLifecycleTimeSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class ActivityLifecycleTimeSpan implements Comparable<ActivityLifecycleTimeSpan> {

    /* JADX INFO: renamed from: e */
    public final TimeSpan f34649e = new TimeSpan();

    /* JADX INFO: renamed from: i */
    public final TimeSpan f34650i = new TimeSpan();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(ActivityLifecycleTimeSpan activityLifecycleTimeSpan) {
        int iCompare = Long.compare(this.f34649e.m31091n(), activityLifecycleTimeSpan.f34649e.m31091n());
        return iCompare == 0 ? Long.compare(this.f34650i.m31091n(), activityLifecycleTimeSpan.f34650i.m31091n()) : iCompare;
    }

    /* JADX INFO: renamed from: d */
    public final TimeSpan m31058d() {
        return this.f34649e;
    }

    /* JADX INFO: renamed from: e */
    public final TimeSpan m31059e() {
        return this.f34650i;
    }
}
