package p523o2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import p188U7.C1583n;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.c */
/* JADX INFO: compiled from: KitFailureRoute.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"", "failure", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "Ljava/lang/ThreadGroup;", "", "c", "(Ljava/lang/ThreadGroup;)Z", "LF2/n;", "a", "LF2/n;", "LOG", "Ljava/lang/Thread$UncaughtExceptionHandler;", "b", "Ljava/lang/Thread$UncaughtExceptionHandler;", "kitThreadPoolExceptionHandler", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C6785c {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f18989a = LoggerFactory.f1319a.m1581a("ThreadFactory");

    /* JADX INFO: renamed from: b */
    public static final Thread.UncaughtExceptionHandler f18990b = new Thread.UncaughtExceptionHandler() { // from class: o2.b
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            C6785c.m22531b(thread, th);
        }
    };

    /* JADX INFO: renamed from: o2.c$a */
    /* JADX INFO: compiled from: KitFailureRoute.android.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ljava/lang/ThreadGroup;", "it", "a", "(Ljava/lang/ThreadGroup;)Ljava/lang/ThreadGroup;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<ThreadGroup, ThreadGroup> {

        /* JADX INFO: renamed from: e */
        public static final a f18991e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadGroup invoke(ThreadGroup it) {
            Intrinsics.m19859f(it, "it");
            return it.getParent();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m22531b(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        f18989a.error("Uncaught exception in an executor thread  " + thread.getName() + "\n", th);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m22532c(ThreadGroup threadGroup) {
        if (Thread.getDefaultUncaughtExceptionHandler() == null) {
            Iterator it = C1583n.m6903i(threadGroup, a.f18991e).iterator();
            while (it.hasNext()) {
                if (!Intrinsics.m19854a(((ThreadGroup) it.next()).getClass(), ThreadGroup.class)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final void m22533d(Throwable failure) {
        Intrinsics.m19859f(failure, "failure");
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        if ((uncaughtExceptionHandler instanceof ThreadGroup) && m22532c((ThreadGroup) uncaughtExceptionHandler)) {
            uncaughtExceptionHandler = f18990b;
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(threadCurrentThread, failure);
        }
    }
}
