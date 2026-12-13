package io.sentry.android.core;

import io.sentry.SentryDate;
import io.sentry.SentryDateProvider;

/* JADX INFO: renamed from: io.sentry.android.core.t, reason: use source file name */
/* JADX INFO: compiled from: AndroidDateUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidDateUtils {

    /* JADX INFO: renamed from: a */
    public static final SentryDateProvider f34695a = new SentryAndroidDateProvider();

    /* JADX INFO: renamed from: a */
    public static SentryDate m31103a() {
        return f34695a.now();
    }
}
