package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.u, reason: use source file name */
/* JADX INFO: compiled from: SentryRandom.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryRandom {

    /* JADX INFO: renamed from: a */
    public static final b f16026a = new b();

    /* JADX INFO: renamed from: io.sentry.util.u$b */
    /* JADX INFO: compiled from: SentryRandom.java */
    public static class b extends ThreadLocal<Random3> {
        public b() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random3 initialValue() {
            return new Random3();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Random3 m18594a() {
        return f16026a.get();
    }
}
