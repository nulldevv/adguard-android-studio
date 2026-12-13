package io.sentry.android.core;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.android.core.X, reason: use source file name */
/* JADX INFO: compiled from: CurrentActivityHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class CurrentActivityHolder {

    /* JADX INFO: renamed from: b */
    public static final CurrentActivityHolder f14588b = new CurrentActivityHolder();

    /* JADX INFO: renamed from: a */
    @Nullable
    public WeakReference<Activity> f14589a;

    @NonNull
    /* JADX INFO: renamed from: c */
    public static CurrentActivityHolder m16663c() {
        return f14588b;
    }

    /* JADX INFO: renamed from: a */
    public void m16664a() {
        this.f14589a = null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Activity m16665b() {
        WeakReference<Activity> weakReference = this.f14589a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m16666d(@NonNull Activity activity) {
        WeakReference<Activity> weakReference = this.f14589a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f14589a = new WeakReference<>(activity);
        }
    }
}
