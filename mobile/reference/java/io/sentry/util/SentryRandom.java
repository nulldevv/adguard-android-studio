package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.u, reason: use source file name */
/* JADX INFO: compiled from: SentryRandom.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryRandom {

    /* JADX INFO: renamed from: a */
    public static final b f35878a = new b();

    /* JADX INFO: renamed from: io.sentry.util.u$b */
    /* JADX INFO: compiled from: SentryRandom.java */
    public static class b extends ThreadLocal<Random> {
        public b() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Random m32774a() {
        return f35878a.get();
    }
}
