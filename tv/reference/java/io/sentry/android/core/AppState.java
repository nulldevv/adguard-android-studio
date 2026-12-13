package io.sentry.android.core;

/* JADX INFO: renamed from: io.sentry.android.core.S, reason: use source file name */
/* JADX INFO: compiled from: AppState.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AppState {

    /* JADX INFO: renamed from: b */
    public static AppState f14541b = new AppState();

    /* JADX INFO: renamed from: a */
    public Boolean f14542a = null;

    /* JADX INFO: renamed from: a */
    public static AppState m16607a() {
        return f14541b;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m16608b() {
        return this.f14542a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m16609c(boolean z9) {
        this.f14542a = Boolean.valueOf(z9);
    }
}
