package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.u, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransportGate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpTransportGate implements ITransportGate {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransportGate f35829a = new NoOpTransportGate();

    /* JADX INFO: renamed from: b */
    public static NoOpTransportGate m32621b() {
        return f35829a;
    }

    @Override // io.sentry.transport.ITransportGate
    /* JADX INFO: renamed from: a */
    public boolean mo30717a() {
        return true;
    }
}
