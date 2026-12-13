package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.B, reason: use source file name */
/* JADX INFO: compiled from: TransportResult.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TransportResult {

    /* JADX INFO: renamed from: io.sentry.transport.B$b */
    /* JADX INFO: compiled from: TransportResult.java */
    public static final class b extends TransportResult {

        /* JADX INFO: renamed from: a */
        public final int f35793a;

        public b(int i10) {
            super();
            this.f35793a = i10;
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: c */
        public int mo32567c() {
            return this.f35793a;
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: d */
        public boolean mo32568d() {
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.B$c */
    /* JADX INFO: compiled from: TransportResult.java */
    public static final class c extends TransportResult {

        /* JADX INFO: renamed from: a */
        public static final c f35794a = new c();

        public c() {
            super();
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: c */
        public int mo32567c() {
            return -1;
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: d */
        public boolean mo32568d() {
            return true;
        }
    }

    public TransportResult() {
    }

    /* JADX INFO: renamed from: a */
    public static TransportResult m32564a() {
        return m32565b(-1);
    }

    /* JADX INFO: renamed from: b */
    public static TransportResult m32565b(int i10) {
        return new b(i10);
    }

    /* JADX INFO: renamed from: e */
    public static TransportResult m32566e() {
        return c.f35794a;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo32567c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo32568d();
}
