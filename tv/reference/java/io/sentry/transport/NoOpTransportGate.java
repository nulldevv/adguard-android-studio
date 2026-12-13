package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.u, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransportGate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpTransportGate implements ITransportGate {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransportGate f15977a = new NoOpTransportGate();

    /* JADX INFO: renamed from: b */
    public static NoOpTransportGate m18441b() {
        return f15977a;
    }

    @Override // io.sentry.transport.ITransportGate
    /* JADX INFO: renamed from: a */
    public boolean mo16537a() {
        return true;
    }
}
