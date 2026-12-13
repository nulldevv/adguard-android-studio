package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.B, reason: use source file name */
/* JADX INFO: compiled from: TransportResult.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TransportResult {

    /* JADX INFO: renamed from: io.sentry.transport.B$b */
    /* JADX INFO: compiled from: TransportResult.java */
    public static final class b extends TransportResult {

        /* JADX INFO: renamed from: a */
        public final int f15941a;

        public b(int i9) {
            super();
            this.f15941a = i9;
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: c */
        public int mo18387c() {
            return this.f15941a;
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: d */
        public boolean mo18388d() {
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.B$c */
    /* JADX INFO: compiled from: TransportResult.java */
    public static final class c extends TransportResult {

        /* JADX INFO: renamed from: a */
        public static final c f15942a = new c();

        public c() {
            super();
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: c */
        public int mo18387c() {
            return -1;
        }

        @Override // io.sentry.transport.TransportResult
        /* JADX INFO: renamed from: d */
        public boolean mo18388d() {
            return true;
        }
    }

    public TransportResult() {
    }

    /* JADX INFO: renamed from: a */
    public static TransportResult m18384a() {
        return m18385b(-1);
    }

    /* JADX INFO: renamed from: b */
    public static TransportResult m18385b(int i9) {
        return new b(i9);
    }

    /* JADX INFO: renamed from: e */
    public static TransportResult m18386e() {
        return c.f15942a;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo18387c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo18388d();
}
