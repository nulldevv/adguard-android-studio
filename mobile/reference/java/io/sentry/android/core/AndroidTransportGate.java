package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryOptions;
import io.sentry.transport.ITransportGate;

/* JADX INFO: renamed from: io.sentry.android.core.E, reason: use source file name */
/* JADX INFO: compiled from: AndroidTransportGate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidTransportGate implements ITransportGate {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f34324a;

    /* JADX INFO: renamed from: io.sentry.android.core.E$a */
    /* JADX INFO: compiled from: AndroidTransportGate.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34325a;

        static {
            int[] iArr = new int[IConnectionStatusProvider.a.values().length];
            f34325a = iArr;
            try {
                iArr[IConnectionStatusProvider.a.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34325a[IConnectionStatusProvider.a.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34325a[IConnectionStatusProvider.a.NO_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AndroidTransportGate(SentryOptions sentryOptions) {
        this.f34324a = sentryOptions;
    }

    @Override // io.sentry.transport.ITransportGate
    /* JADX INFO: renamed from: a */
    public boolean mo30717a() {
        return m30718b(this.f34324a.getConnectionStatusProvider().mo30250b());
    }

    /* JADX INFO: renamed from: b */
    public boolean m30718b(IConnectionStatusProvider.a aVar) {
        int i10 = a.f34325a[aVar.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }
}
