package io.sentry.android.core;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.android.core.X, reason: use source file name */
/* JADX INFO: compiled from: CurrentActivityHolder.java */
/* JADX INFO: loaded from: classes3.dex */
public class CurrentActivityHolder {

    /* JADX INFO: renamed from: b */
    public static final CurrentActivityHolder f34440b = new CurrentActivityHolder();

    /* JADX INFO: renamed from: a */
    @Nullable
    public WeakReference<Activity> f34441a;

    @NonNull
    /* JADX INFO: renamed from: c */
    public static CurrentActivityHolder m30843c() {
        return f34440b;
    }

    /* JADX INFO: renamed from: a */
    public void m30844a() {
        this.f34441a = null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Activity m30845b() {
        WeakReference<Activity> weakReference = this.f34441a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m30846d(@NonNull Activity activity) {
        WeakReference<Activity> weakReference = this.f34441a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f34441a = new WeakReference<>(activity);
        }
    }
}
