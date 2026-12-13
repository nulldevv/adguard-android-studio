package p247Y6;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import p177R6.C1895b;
import p187S6.Function2;

/* JADX INFO: renamed from: Y6.k, reason: use source file name */
/* JADX INFO: compiled from: SchedulerPoolFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SchedulerPoolFactory {

    /* JADX INFO: renamed from: a */
    public static final boolean f12482a = m13903b(true, "rx3.purge-enabled", true, true, new a());

    /* JADX INFO: renamed from: Y6.k$a */
    /* JADX INFO: compiled from: SchedulerPoolFactory.java */
    public static final class a implements Function2<String, String> {
        @Override // p187S6.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ScheduledExecutorService m13902a(ThreadFactory threadFactory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(f12482a);
        return scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13903b(boolean z9, String str, boolean z10, boolean z11, Function2<String, String> function2) {
        if (!z9) {
            return z11;
        }
        try {
            String strApply = function2.apply(str);
            return strApply == null ? z10 : "true".equals(strApply);
        } catch (Throwable th) {
            C1895b.m10372b(th);
            return z10;
        }
    }
}
