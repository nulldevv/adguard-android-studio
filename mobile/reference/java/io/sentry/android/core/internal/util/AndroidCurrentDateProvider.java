package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import io.sentry.transport.ICurrentDateProvider;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidCurrentDateProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidCurrentDateProvider implements ICurrentDateProvider {

    /* JADX INFO: renamed from: a */
    public static final ICurrentDateProvider f34567a = new AndroidCurrentDateProvider();

    /* JADX INFO: renamed from: b */
    public static ICurrentDateProvider m30990b() {
        return f34567a;
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    /* JADX INFO: renamed from: a */
    public long mo30862a() {
        return SystemClock.uptimeMillis();
    }
}
