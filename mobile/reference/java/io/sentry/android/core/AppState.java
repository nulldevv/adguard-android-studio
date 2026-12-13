package io.sentry.android.core;

/* JADX INFO: renamed from: io.sentry.android.core.S, reason: use source file name */
/* JADX INFO: compiled from: AppState.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AppState {

    /* JADX INFO: renamed from: b */
    public static AppState f34393b = new AppState();

    /* JADX INFO: renamed from: a */
    public Boolean f34394a = null;

    /* JADX INFO: renamed from: a */
    public static AppState m30787a() {
        return f34393b;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m30788b() {
        return this.f34394a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m30789c(boolean z9) {
        this.f34394a = Boolean.valueOf(z9);
    }
}
