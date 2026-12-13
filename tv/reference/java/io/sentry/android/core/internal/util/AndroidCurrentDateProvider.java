package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import io.sentry.transport.ICurrentDateProvider;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidCurrentDateProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidCurrentDateProvider implements ICurrentDateProvider {

    /* JADX INFO: renamed from: a */
    public static final ICurrentDateProvider f14715a = new AndroidCurrentDateProvider();

    /* JADX INFO: renamed from: b */
    public static ICurrentDateProvider m16810b() {
        return f14715a;
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    /* JADX INFO: renamed from: a */
    public long mo16682a() {
        return SystemClock.uptimeMillis();
    }
}
