package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryOptions;
import io.sentry.transport.ITransportGate;

/* JADX INFO: renamed from: io.sentry.android.core.E, reason: use source file name */
/* JADX INFO: compiled from: AndroidTransportGate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidTransportGate implements ITransportGate {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f14472a;

    /* JADX INFO: renamed from: io.sentry.android.core.E$a */
    /* JADX INFO: compiled from: AndroidTransportGate.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14473a;

        static {
            int[] iArr = new int[IConnectionStatusProvider.a.values().length];
            f14473a = iArr;
            try {
                iArr[IConnectionStatusProvider.a.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14473a[IConnectionStatusProvider.a.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14473a[IConnectionStatusProvider.a.NO_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AndroidTransportGate(SentryOptions sentryOptions) {
        this.f14472a = sentryOptions;
    }

    @Override // io.sentry.transport.ITransportGate
    /* JADX INFO: renamed from: a */
    public boolean mo16537a() {
        return m16538b(this.f14472a.getConnectionStatusProvider().mo16070b());
    }

    /* JADX INFO: renamed from: b */
    public boolean m16538b(IConnectionStatusProvider.a aVar) {
        int i9 = a.f14473a[aVar.ordinal()];
        return i9 == 1 || i9 == 2 || i9 == 3;
    }
}
